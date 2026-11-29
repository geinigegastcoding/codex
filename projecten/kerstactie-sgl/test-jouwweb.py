"""Check the distributable without contacting JouwWeb or modifying a page."""
from base64 import b64decode
from html.parser import HTMLParser
from html import unescape
from hashlib import sha256
from io import BytesIO
from pathlib import Path
import re
import subprocess
import sys
from PIL import Image

project = Path(__file__).resolve().parent
html = (project / 'jouwweb-embed.html').read_text(encoding='utf-8')

class Links(HTMLParser):
    def __init__(self):
        super().__init__()
        self.ids, self.internal, self.labels = [], [], []
    def handle_starttag(self, tag, attrs):
        attrs = dict(attrs)
        if 'id' in attrs:
            self.ids.append(attrs['id'])
        if attrs.get('href', '').startswith('#'):
            self.internal.append(attrs['href'][1:])
        self.labels.extend(attrs.get('aria-labelledby', '').split())

fingerprint = re.search(r'bronversie: ([0-9a-f]{64})', html)
assert fingerprint, 'Source fingerprint missing'
digest = sha256()
for source in ('index.html', 'style.css', 'maak-jouwweb.py', 'assets/winterlandschap-definitief.png', 'assets/winterlandschap-mobiel.png', 'assets/kerstlantaarn.png'):
    digest.update(source.encode('utf-8') + b'\0')
    digest.update((project / source).read_bytes())
assert digest.hexdigest() == fingerprint.group(1), 'Embed is older than its source; regenerate it'

generation = subprocess.run([sys.executable, str(project / 'maak-jouwweb.py'), '--check'], capture_output=True, text=True)
assert generation.returncode == 0, generation.stderr + generation.stdout

source_html = (project / 'index.html').read_text(encoding='utf-8-sig')
source_font = re.search(r'<link href="(https://fonts\.googleapis\.com/css2\?[^"]+)" rel="stylesheet">', source_html)
embed_font = re.search(r"@import url\('([^']+)'\)", html)
assert source_font and embed_font and unescape(source_font.group(1)) == embed_font.group(1), 'Fonts in embed differ from source'

parsed = Links()
parsed.feed(html)
assert len(parsed.ids) == len(set(parsed.ids)), 'Duplicate IDs in the embed'
assert set(parsed.internal + parsed.labels) <= set(parsed.ids), 'A link or label points to a missing ID'
assert 'assets/' not in html and '<script src=' not in html, 'Embed depends on local files'
images = re.findall(r'data:image/jpeg;base64,([A-Za-z0-9+/=]+)', html)
assert len(images) == 2 and len(set(images)) == 2, 'Expected exactly one desktop and one mobile landscape'
for image in images:
    Image.open(BytesIO(b64decode(image, validate=True))).verify()
doodle = re.search(r'data:image/webp;base64,([A-Za-z0-9+/=]+)', html)
assert doodle, 'Christmas illustration is missing from the embed'
with Image.open(BytesIO(b64decode(doodle.group(1), validate=True))) as illustration:
    assert 'A' in illustration.getbands() and illustration.getchannel('A').getextrema()[0] == 0, 'Illustration must remain transparent'
assert '@container(max-width:760px)' in html and 'container-type:inline-size' in html, 'Narrow embeds lack a container layout'
assert 'outline-color:#fff' in html, 'Focus indicator on dark backgrounds is missing'
for expected in ('Winkel Athena', 'Winkel Socrates', 'Voorbeeld van een goed doel'):
    assert expected in html, f'Missing content: {expected}'

script = html.split('<script>', 1)[1].split('</script>', 1)[0]
node = r"""
const vm = require('vm');
const script = process.argv[1];
function scenario({ reduced = false, top = -40, bottom = 500, relocated = false, missing = false } = {}) {
  const flakes = [];
  let listener;
  const snow = { appendChild(flake) { flakes.push(flake); } };
  const root = { matches: () => true, querySelector: () => snow, getBoundingClientRect: () => ({ top, bottom }) };
  const context = {
    document: {
      currentScript: relocated || missing ? null : { previousElementSibling: root },
      querySelector: () => missing ? null : root,
      createElement: () => ({ style: {}, addEventListener() {} })
    },
    window: { innerHeight: 800, addEventListener: (_, callback) => { listener = callback; } },
    matchMedia: () => ({ matches: reduced }),
    Date: { now: () => 1000 }, Math
  };
  vm.runInNewContext(script, context);
  if (listener) { listener(); listener(); }
  return flakes;
}
let flakes = scenario();
if (flakes.length !== 2 || !flakes[0].style.cssText.includes('top:40px')) throw Error('Visible scroll or throttle is wrong');
if (scenario({ relocated: true }).length !== 2) throw Error('Relocated script fallback failed');
if (scenario({ reduced: true }).length !== 0) throw Error('Reduced motion must suppress snow');
if (scenario({ top: 900, bottom: 1700 }).length !== 0) throw Error('Off-screen embed should not create snow');
if (scenario({ missing: true }).length !== 0) throw Error('Missing embed should be safe');
"""
result = subprocess.run(['node', '-e', node, script], capture_output=True, text=True)
assert result.returncode == 0, result.stderr
print('OK: source fingerprint, embedded image, navigation, labels, container layout, focus and snow fallbacks')
