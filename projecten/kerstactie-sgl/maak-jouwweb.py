"""Maak één zelfstandig codeblok voor het JouwWeb Embed Code-element."""
import argparse
from base64 import b64encode
from io import BytesIO
from hashlib import sha256
from html import unescape
from pathlib import Path
import re
from PIL import Image

project = Path(__file__).resolve().parent
html = (project / 'index.html').read_text(encoding='utf-8-sig')
css = (project / 'style.css').read_text(encoding='utf-8-sig')
body = html.split('<body>', 1)[1].split('</body>', 1)[0]
body = body.replace('<script src="script.js"></script>', '')
ids = re.findall(r'\bid="([\w-]+)"', body)
for name in sorted(set(ids), key=len, reverse=True):
    body = body.replace(f'id="{name}"', f'id="sgl-{name}"')
    body = body.replace(f'href="#{name}"', f'href="#sgl-{name}"')
    body = body.replace(f'aria-labelledby="{name}"', f'aria-labelledby="sgl-{name}"')

images = {}
for image_name in ('winterlandschap-definitief.png', 'winterlandschap-mobiel.png'):
    image = Image.open(project / 'assets' / image_name).convert('RGB')
    encoded_image = BytesIO()
    image.save(encoded_image, format='JPEG', quality=84, optimize=True, progressive=True)
    images['assets/' + image_name] = 'data:image/jpeg;base64,' + b64encode(encoded_image.getvalue()).decode('ascii')
doodle = Image.open(project / 'assets' / 'kerstlantaarn.png').convert('RGBA')
encoded_doodle = BytesIO()
doodle.save(encoded_doodle, format='WEBP', quality=90, method=4)
images['assets/kerstlantaarn.png'] = 'data:image/webp;base64,' + b64encode(encoded_doodle.getvalue()).decode('ascii')
css = css.replace("vw", "cqw")
# JouwWeb themes can set a very small html font-size. Keep the component's
# intended sizing while still respecting a larger user-configured root size.
css = re.sub(r'(?<![\w.])((?:\d+(?:\.\d+)?|\.\d+))rem\b',
             lambda m: 'calc(' + m.group(1) + ' * var(--sgl-rem))', css)
css = css.replace("url('assets/winterlandschap-mobiel.png')", "var(--sgl-mobile-background)")
css = css.replace('#snow', '#sgl-snow').replace('@keyframes fall', '@keyframes sgl-snow-fall').replace('animation:fall ', 'animation:sgl-snow-fall ')
keyframes = re.search(r'@keyframes\s+sgl-snow-fall\s*\{\s*to\s*\{[^{}]*\}\s*\}', css)
if not keyframes:
    raise ValueError('Snow keyframes were not found')
keyframe_text = keyframes.group()
css = css[:keyframes.start()] + css[keyframes.end():]

def scope_rule(match):
    selectors, declarations = match.groups()
    scoped = []
    for selector in selectors.split(','):
        selector = selector.strip()
        if selector in (':root', 'html', 'body'):
            scoped.append('.sgl-kerstactie')
        elif selector == '*':
            scoped.extend(('.sgl-kerstactie', '.sgl-kerstactie *'))
        else:
            scoped.append('.sgl-kerstactie ' + selector)
    return ','.join(scoped) + '{' + declarations + '}'

css = re.sub(r'([^{}]+)\{([^{}]*)\}', scope_rule, css)
# Keep viewport media queries as fallbacks, and add equivalent queries for a
# narrow JouwWeb element on a wide screen. Container queries affect descendants.
container_rules = []
for match in list(re.finditer(r'@media\(max-width:\s*(?:760|380)px\)\s*\{', css)):
    level, end = 1, match.end()
    while level and end < len(css):
        level += (css[end] == '{') - (css[end] == '}')
        end += 1
    if level:
        raise ValueError('Unclosed responsive rule')
    container_rules.append(css[match.start():end].replace('@media', '@container', 1))
css += '\n' + '\n'.join(container_rules)
css += '\n' + keyframe_text
css += '\n.sgl-kerstactie{--sgl-rem:max(1rem,16px);font-size:var(--sgl-rem);position:relative;overflow:hidden;container-type:inline-size}\n'
for image_name, image_uri in images.items():
    css = css.replace(image_name, image_uri)
    body = body.replace(image_name, image_uri)
css += '\n.sgl-kerstactie{--sgl-mobile-background:url(\"' + images['assets/winterlandschap-mobiel.png'] + '\")}\n'
css += '.sgl-kerstactie #sgl-snow{position:absolute}\n'
script = r'''(() => {
  const sibling = document.currentScript?.previousElementSibling;
  const root = sibling?.matches('.sgl-kerstactie') ? sibling : document.querySelector('.sgl-kerstactie');
  const snow = root?.querySelector('#sgl-snow');
  if (!root || !snow) return;
  let last = 0;
  window.addEventListener('scroll', () => {
    const bounds = root.getBoundingClientRect();
    if (bounds.bottom <= 0 || bounds.top >= window.innerHeight ||
        matchMedia('(prefers-reduced-motion: reduce)').matches || Date.now() - last < 140) return;
    last = Date.now();
    for (let i = 0; i < 2; i++) {
      const flake = document.createElement('span');
      const size = 3 + Math.random() * 5;
      flake.className = 'flake';
      flake.style.cssText = `top:${Math.max(0, -bounds.top)}px;left:${Math.random() * 100}%;width:${size}px;height:${size}px;--drift:${Math.random() * 100 - 50}px;animation-duration:${4 + Math.random() * 3}s`;
      snow.appendChild(flake);
      flake.addEventListener('animationend', () => flake.remove());
    }
  }, { passive: true });
})();'''
font_link = re.search(r'<link href="(https://fonts\.googleapis\.com/css2\?[^"]+)" rel="stylesheet">', html)
if not font_link:
    raise ValueError('Google Fonts stylesheet in index.html was not found')
fonts = "@import url('" + unescape(font_link.group(1)) + "');"
digest = sha256()
for source in ('index.html', 'style.css', 'maak-jouwweb.py', 'assets/winterlandschap-definitief.png', 'assets/winterlandschap-mobiel.png', 'assets/kerstlantaarn.png'):
    digest.update(source.encode('utf-8') + b'\0')
    digest.update((project / source).read_bytes())
output = f'<!-- Kerstactie SGL; bronversie: {digest.hexdigest()} -->\n<style>\n' + fonts + '\n' + css + '\n</style>\n<div class="sgl-kerstactie">\n' + body + '\n</div>\n<script>\n' + script + '\n</script>\n'
parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('--check', action='store_true', help='Controleer of het bestaande codeblok overeenkomt met de bron')
args = parser.parse_args()
target = project / 'jouwweb-embed.html'
if args.check:
    if not target.exists() or target.read_text(encoding='utf-8') != output:
        raise SystemExit('JouwWeb-codeblok wijkt af van de gegenereerde inhoud; maak het opnieuw')
    print('OK: JouwWeb-codeblok komt overeen met de bron')
else:
    target.write_text(output, encoding='utf-8')
    print(f'JouwWeb-codeblok: {len(output):,} tekens; afbeeldingen: {len(images)}')
