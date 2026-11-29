const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const vm = require('node:vm');

let onMessage, onCommand, releaseState;
const sent = [];
let status = 'idle';
let streamRequests = 0;
const chrome = {
  action: { onClicked: { addListener() {} }, setBadgeBackgroundColor: async () => {}, setBadgeText: async () => {} },
  commands: { onCommand: { addListener: listener => { onCommand = listener; } } },
  runtime: {
    id: 'frame',
    getURL: name => `chrome-extension://frame/${name}`,
    getContexts: async () => [{ contextType: 'OFFSCREEN_DOCUMENT' }],
    onMessage: { addListener: listener => { onMessage = listener; } },
    sendMessage: async message => {
      sent.push(message);
      if (message.type === 'state') {
        if (releaseState === undefined) await new Promise(resolve => { releaseState = resolve; });
        return { status };
      }
      return { ok: true };
    }
  },
  tabCapture: { getMediaStreamId: async () => { streamRequests++; return 'stream'; } }
};
vm.runInNewContext(fs.readFileSync(path.join(__dirname, '..', 'background.js'), 'utf8'), { chrome, Promise, Error });

function requestStart() {
  return new Promise(resolve => onMessage({ type: 'frame-start' }, { id: 'frame', tab: { id: 1 } }, resolve));
}

(async () => {
  const first = requestStart();
  await Promise.resolve();
  const second = requestStart();
  assert.equal((await second).ok, false, 'a second start must not race the first');
  releaseState();
  assert.equal((await first).ok, true);
  assert.equal(streamRequests, 1, 'only one capture stream should be requested');

  status = 'recording';
  await onCommand('stop-recording');
  assert(sent.some(message => message.type === 'stop' && !message.target), 'the shortcut must reach screen/window recording');
  assert(sent.some(message => message.type === 'stop' && message.target === 'recorder'), 'the shortcut must reach tab recording');
  console.log('Background recording concurrency and stop shortcut: PASS');
})().catch(error => { console.error(error); process.exitCode = 1; });
