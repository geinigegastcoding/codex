(() => {
  if (window.__frameScreenOptions) {
    window.__frameScreenOptions.open();
    return;
  }
  const host = document.createElement('div');
  host.style.cssText = 'all:initial;position:fixed;z-index:2147483647;right:16px;top:16px;width:min(1050px,calc(100vw - 32px));height:min(850px,calc(100vh - 32px));';
  const shadow = host.attachShadow({ mode: 'closed' });
  const style = document.createElement('style');
  style.textContent = `
    :host { color-scheme: light; }
    .panel { height:100%; background:#f5f6f2; border:1px solid #cdd9ce; border-radius:14px; box-shadow:0 16px 60px #14291c45; overflow:hidden; display:flex; flex-direction:column; }
    .bar { height:43px; flex:none; display:flex; align-items:center; padding:0 12px 0 16px; gap:8px; background:#244b36; color:white; font:600 13px Segoe UI, sans-serif; }
    .dot { width:8px; height:8px; border-radius:50%; background:#a4c9ab; }
    .live { background:#ff8b7a; }
    .title { flex:1; }
    button { border:0; border-radius:6px; background:transparent; color:white; padding:5px 9px; font:inherit; cursor:pointer; }
    button:hover { background:#ffffff20; }
    button:focus-visible { outline:2px solid white; }
    iframe { width:100%; flex:1; min-height:0; border:0; background:#f5f6f2; }
  `;
  const panel = document.createElement('div'); panel.className = 'panel';
  const bar = document.createElement('div'); bar.className = 'bar';
  const dot = document.createElement('span'); dot.className = 'dot';
  const title = document.createElement('span'); title.className = 'title'; title.textContent = 'Frame recorder';
  const minimize = document.createElement('button'); minimize.textContent = 'Minimize'; minimize.setAttribute('aria-label', 'Minimize recorder');
  const close = document.createElement('button'); close.textContent = '×'; close.setAttribute('aria-label', 'Close recorder');
  const frame = document.createElement('iframe');
  frame.title = 'Frame screen recorder'; frame.allow = 'display-capture';
  frame.src = chrome.runtime.getURL('recorder.html');
  bar.append(dot, title, minimize, close); panel.append(bar, frame); shadow.append(style, panel);
  document.documentElement.append(host);
  let collapsed = false, active = false;
  let ready = false;
  const loadWarning = setTimeout(() => { if (!ready) title.textContent = 'Frame was blocked by this page. Try another website.'; }, 5000);
  function toggle(value) {
    collapsed = value;
    host.style.width = collapsed ? 'min(280px,calc(100vw - 32px))' : 'min(1050px,calc(100vw - 32px))';
    host.style.height = collapsed ? '44px' : 'min(850px,calc(100vh - 32px))';
    minimize.textContent = collapsed ? 'Open' : 'Minimize';
    minimize.setAttribute('aria-label', collapsed ? 'Open recorder' : 'Minimize recorder');
  }
  minimize.addEventListener('click', () => toggle(!collapsed));
  close.addEventListener('click', () => {
    if (active && !confirm('A recording is in progress. Closing Frame will discard it. Stop and save it first. Close anyway?')) return;
    clearTimeout(loadWarning); host.remove(); chrome.runtime.onMessage.removeListener(onMessage); delete window.__frameScreenOptions;
  });
  function onMessage(message, sender) {
    if (sender.id !== chrome.runtime.id) return;
    if (message.type === 'frame-ready') { ready = true; clearTimeout(loadWarning); title.textContent = 'Frame recorder'; return; }
    if (message.type !== 'frame-state') return;
    active = message.active; dot.classList.toggle('live', active);
    title.textContent = active ? 'Frame is recording' : 'Frame recorder';
  }
  chrome.runtime.onMessage.addListener(onMessage);
  window.__frameScreenOptions = { open() { toggle(false); } };
})();
