let creating;
let starting = false;

async function ensureRecorder() {
  const url = chrome.runtime.getURL('offscreen.html');
  const contexts = await chrome.runtime.getContexts({ contextTypes: ['OFFSCREEN_DOCUMENT'], documentUrls: [url] });
  if (contexts.length) return;
  if (!creating) creating = chrome.offscreen.createDocument({ url: 'offscreen.html', reasons: ['USER_MEDIA', 'BLOBS'], justification: 'Record the selected tab and save the video.' }).finally(() => { creating = null; });
  await creating;
}
async function state() {
  const contexts = await chrome.runtime.getContexts({ contextTypes: ['OFFSCREEN_DOCUMENT'] });
  if (!contexts.length) return { status: 'idle' };
  return chrome.runtime.sendMessage({ target: 'recorder', type: 'state' });
}
async function setBadge(status) {
  await chrome.action.setBadgeBackgroundColor({ color: '#c64f40' });
  await chrome.action.setBadgeText({ text: status === 'recording' ? 'REC' : status === 'save-error' ? '!' : '' });
}
async function downloadVideo(url, filename) {
  let id;
  return new Promise((resolve, reject) => {
    function finish(state, error) {
      if (state !== 'complete' && state !== 'interrupted') return;
      chrome.downloads.onChanged.removeListener(changed);
      if (state === 'complete') resolve({ ok: true });
      else reject(new Error(error || 'The download was interrupted.'));
    }
    function changed(delta) { if (delta.id === id && delta.state?.current) finish(delta.state.current, delta.error?.current); }
    chrome.downloads.onChanged.addListener(changed);
    chrome.downloads.download({ url, filename, saveAs: false }).then(async downloadId => {
      id = downloadId;
      const [item] = await chrome.downloads.search({ id });
      if (item) finish(item.state, item.error);
    }).catch(error => { chrome.downloads.onChanged.removeListener(changed); reject(error); });
  });
}
chrome.action.onClicked.addListener(async tab => {
  try {
    const current = await state();
    await chrome.scripting.executeScript({ target: { tabId: tab.id }, files: ['overlay.js'] });
    await chrome.tabs.sendMessage(tab.id, { type: 'frame-open', state: current });
  } catch (error) {
    await chrome.action.setBadgeText({ tabId: tab.id, text: '!' });
    await chrome.action.setTitle({ tabId: tab.id, title: 'Frame cannot open on this page. Try a regular website.' });
  }
});

chrome.commands.onCommand.addListener(async command => {
  if (command === 'stop-recording') {
    chrome.runtime.sendMessage({ type: 'stop' }).catch(() => {});
    try { if ((await state()).status === 'recording') await chrome.runtime.sendMessage({ target: 'recorder', type: 'stop' }); } catch (_) {}
  }
});

chrome.runtime.onMessage.addListener((message, sender, respond) => {
  if (sender.id !== chrome.runtime.id || message.target === 'recorder') return;
  if (message.type === 'frame-start' && sender.tab) {
    (async () => {
      if (starting) throw new Error('A recording is already starting.');
      starting = true;
      try {
        if ((await state()).status !== 'idle') throw new Error('A recording is already in progress or needs to be saved.');
        await ensureRecorder();
        const streamId = await chrome.tabCapture.getMediaStreamId({ targetTabId: sender.tab.id });
        const result = await chrome.runtime.sendMessage({ target: 'recorder', type: 'start', streamId, area: message.area, duration: message.duration, audio: message.audio });
        if (!result.ok) throw new Error(result.error);
        return result;
      } finally { starting = false; }
    })().then(respond, error => respond({ ok: false, error: error.message }));
    return true;
  }
  if (message.type === 'frame-stop' || message.type === 'frame-retry') {
    chrome.runtime.sendMessage({ target: 'recorder', type: message.type === 'frame-stop' ? 'stop' : 'retry' }).then(respond, error => respond({ ok: false, error: error.message }));
    return true;
  }
  if (message.type === 'screen-options' && sender.tab) {
    chrome.scripting.executeScript({ target: { tabId: sender.tab.id }, files: ['screen-options.js'] }).then(() => respond({ ok: true }), error => respond({ ok: false, error: error.message }));
    return true;
  }
  if ((message.type === 'frame-state' || message.type === 'frame-ready') && sender.tab && sender.url?.startsWith(chrome.runtime.getURL('recorder.html'))) {
    chrome.tabs.sendMessage(sender.tab.id, message).catch(() => {});
  }
  if (message.type === 'recorder-state' && !sender.tab) {
    setBadge(message.status).catch(() => {});
    chrome.tabs.query({}).then(tabs => Promise.allSettled(tabs.map(tab => chrome.tabs.sendMessage(tab.id, { type: 'frame-state', status: message.status, error: message.error }))));
  }
  if (message.type === 'download-video' && !sender.tab) {
    downloadVideo(message.url, message.filename).then(respond, error => respond({ ok: false, error: error.message }));
    return true;
  }
});
