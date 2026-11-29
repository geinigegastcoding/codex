(() => {
  if (window.__frameSelection) return;
  const host = document.createElement('div');
  host.style.cssText = 'all:initial;position:fixed;inset:0;z-index:2147483647;';
  const root = host.attachShadow({ mode: 'closed' });
  const style = document.createElement('style');
  style.textContent = `
    :host { color-scheme:light; font-family:Segoe UI,Arial,sans-serif; }
    * { box-sizing:border-box; }
    .surface { position:fixed; inset:0; cursor:crosshair; background:rgba(13,29,21,.22); }
    :host(.has-area) .surface { background:transparent; }
    .box { position:fixed; border:2px solid #fff; outline:1px dashed #244d38; box-shadow:0 0 0 9999px rgba(13,29,21,.27); display:none; cursor:move; touch-action:none; }
    .box:focus-visible { outline:2px solid #3b8057; outline-offset:3px; }
    .handle { position:absolute; width:11px; height:11px; padding:0; border:1px solid #244d38; border-radius:2px; background:#fff; }
    .handle:hover { background:#e5f0e6; }
    .handle[data-edge=nw] { left:-6px; top:-6px; cursor:nwse-resize; }
    .handle[data-edge=n] { left:calc(50% - 5px); top:-6px; cursor:ns-resize; }
    .handle[data-edge=ne] { right:-6px; top:-6px; cursor:nesw-resize; }
    .handle[data-edge=e] { right:-6px; top:calc(50% - 5px); cursor:ew-resize; }
    .handle[data-edge=se] { right:-6px; bottom:-6px; cursor:nwse-resize; }
    .handle[data-edge=s] { left:calc(50% - 5px); bottom:-6px; cursor:ns-resize; }
    .handle[data-edge=sw] { left:-6px; bottom:-6px; cursor:nesw-resize; }
    .handle[data-edge=w] { left:-6px; top:calc(50% - 5px); cursor:ew-resize; }
    .size { position:absolute; top:-27px; left:-1px; padding:4px 7px; border-radius:4px; background:#163b28; color:white; font-size:11px; font-weight:600; white-space:nowrap; }
    .panel { position:fixed; top:24px; left:50%; transform:translateX(-50%); display:flex; align-items:center; gap:12px; padding:12px 14px; border:1px solid #dce5dc; border-radius:12px; box-shadow:0 8px 32px #172c1f38; background:#fff; color:#24372a; font:13px Segoe UI,Arial,sans-serif; cursor:default; width:max-content; max-width:calc(100vw - 24px); flex-wrap:wrap; }
    .mark { width:11px; height:11px; border-radius:50%; background:#e66a5b; flex:none; }
    .label { font-weight:700; white-space:nowrap; }
    .hint { color:#607466; white-space:nowrap; }
    button { border:0; border-radius:7px; padding:9px 11px; background:#edf3ed; color:#244331; font:600 12px Segoe UI,Arial,sans-serif; cursor:pointer; }
    button:hover { background:#dfeadf; }
    button:focus-visible,input:focus-visible { outline:2px solid #397a55; outline-offset:2px; }
    .primary { color:white; background:#285b40; }
    .primary:hover { background:#1f4932; }
    .stop { background:#b34e40; color:white; }
    .stop:hover { background:#933c32; }
    .close { background:transparent; font-size:18px; padding:3px 7px; }
    input[type=number] { width:65px; padding:8px; border:1px solid #cfdbd0; border-radius:7px; font:inherit; }
    label { white-space:nowrap; display:flex; align-items:center; gap:5px; }
    .error { width:100%; color:#a23429; line-height:1.4; }
    [hidden] { display:none !important; }
    .live .surface { background:transparent; pointer-events:none; }
    .live .panel { top:18px; right:18px; left:auto; transform:none; }
  `;
  const surface = document.createElement('div'); surface.className = 'surface';
  const box = document.createElement('div'); box.className = 'box';
  box.tabIndex = 0; box.setAttribute('role', 'group');
  box.setAttribute('aria-label', 'Selected area. Drag to move; drag the handles to resize. Use arrow keys to move, or Shift and arrow keys to resize.');
  const size = document.createElement('span'); size.className = 'size'; box.append(size);
  for (const edge of ['nw', 'n', 'ne', 'e', 'se', 's', 'sw', 'w']) {
    const handle = document.createElement('span'); handle.className = 'handle'; handle.dataset.edge = edge; box.append(handle);
  }
  const panel = document.createElement('div'); panel.className = 'panel';
  panel.innerHTML = `<span class="mark"></span><span class="label">Frame</span><span class="hint">Drag to select an area</span><button class="full">Full tab</button><button class="other">Screen or window</button><label class="duration" hidden>Seconds <input type="number" min="1" max="86400" placeholder="∞" aria-label="Duration in seconds"></label><label class="audio" hidden><input type="checkbox"> Tab audio</label><button class="primary" hidden>Start recording</button><button class="stop" hidden>Stop & save</button><button class="retry" hidden>Retry download</button><button class="close" aria-label="Close">×</button><span class="error" role="status" hidden></span>`;
  root.append(style, surface, box, panel); document.documentElement.append(host);
  const q = selector => panel.querySelector(selector);
  const hint = q('.hint'), error = q('.error'), start = q('.primary'), stop = q('.stop'), retry = q('.retry');
  let origin, area = null, mode = 'select', drag = null, busy = false;
  const showError = text => { error.textContent = text; error.hidden = !text; };
  function cleanup() { window.removeEventListener('keydown', key); window.removeEventListener('resize', resized); chrome.runtime.onMessage.removeListener(onMessage); host.remove(); delete window.__frameSelection; }
  function controls(selected) {
    q('.duration').hidden = !selected; q('.audio').hidden = !selected; start.hidden = !selected;
    hint.textContent = selected ? (area ? `${Math.round(area.w)} × ${Math.round(area.h)} px` : 'Entire tab') : 'Drag to select an area';
  }
  function updateBox() {
    host.classList.toggle('has-area', !!area);
    if (!area) { box.style.display = 'none'; return; }
    Object.assign(box.style, { display: 'block', left: `${area.x}px`, top: `${area.y}px`, width: `${area.w}px`, height: `${area.h}px` });
    size.textContent = `${Math.round(area.w)} × ${Math.round(area.h)}`;
  }
  surface.addEventListener('pointerdown', event => {
    if (mode !== 'select') return;
    event.preventDefault(); drag = { type: 'draw' }; origin = { x: event.clientX, y: event.clientY }; area = null;
    surface.setPointerCapture(event.pointerId); controls(false); showError('');
  });
  surface.addEventListener('pointermove', event => {
    if (drag?.type !== 'draw') return;
    const x = Math.max(0, Math.min(innerWidth, event.clientX)), y = Math.max(0, Math.min(innerHeight, event.clientY));
    area = { x: Math.min(origin.x, x), y: Math.min(origin.y, y), w: Math.abs(x - origin.x), h: Math.abs(y - origin.y) };
    updateBox();
  });
  surface.addEventListener('pointerup', () => {
    if (drag?.type !== 'draw') return;
    drag = null;
    if (!area || area.w < 10 || area.h < 10) { area = null; updateBox(); showError('Draw an area at least 10 pixels wide and tall.'); return; }
    controls(true);
  });
  surface.addEventListener('pointercancel', () => { drag = null; area = null; updateBox(); controls(false); });
  const clamp = (value, min, max) => Math.min(max, Math.max(min, value));
  box.addEventListener('pointerdown', event => {
    if (mode !== 'select' || !area) return;
    event.preventDefault(); event.stopPropagation();
    const tinyCenter = (area.w < 24 || area.h < 24) &&
      Math.abs(event.clientX - area.x - area.w / 2) <= Math.min(4, area.w / 4) &&
      Math.abs(event.clientY - area.y - area.h / 2) <= Math.min(4, area.h / 4);
    drag = { type: tinyCenter ? 'move' : event.target.dataset.edge || 'move', x: event.clientX, y: event.clientY, original: { ...area } };
    box.setPointerCapture(event.pointerId); box.focus();
  });
  box.addEventListener('pointermove', event => {
    if (!drag || drag.type === 'draw') return;
    const dx = event.clientX - drag.x, dy = event.clientY - drag.y, old = drag.original;
    if (drag.type === 'move') {
      area = { ...old, x: clamp(old.x + dx, 0, innerWidth - old.w), y: clamp(old.y + dy, 0, innerHeight - old.h) };
    } else {
      let left = old.x, top = old.y, right = old.x + old.w, bottom = old.y + old.h;
      if (drag.type.includes('w')) left = clamp(old.x + dx, 0, right - 10);
      if (drag.type.includes('e')) right = clamp(old.x + old.w + dx, left + 10, innerWidth);
      if (drag.type.includes('n')) top = clamp(old.y + dy, 0, bottom - 10);
      if (drag.type.includes('s')) bottom = clamp(old.y + old.h + dy, top + 10, innerHeight);
      area = { x: left, y: top, w: right - left, h: bottom - top };
    }
    updateBox(); controls(true);
  });
  box.addEventListener('pointerup', () => { drag = null; });
  box.addEventListener('pointercancel', () => { if (drag?.original) area = drag.original; drag = null; updateBox(); controls(true); });
  box.addEventListener('keydown', event => {
    if (!area || !['ArrowLeft', 'ArrowRight', 'ArrowUp', 'ArrowDown'].includes(event.key)) return;
    event.preventDefault();
    const dx = event.key === 'ArrowLeft' ? -1 : event.key === 'ArrowRight' ? 1 : 0;
    const dy = event.key === 'ArrowUp' ? -1 : event.key === 'ArrowDown' ? 1 : 0;
    if (event.shiftKey) {
      area.w = clamp(area.w + dx, 10, innerWidth - area.x);
      area.h = clamp(area.h + dy, 10, innerHeight - area.y);
    } else {
      area.x = clamp(area.x + dx, 0, innerWidth - area.w);
      area.y = clamp(area.y + dy, 0, innerHeight - area.h);
    }
    updateBox(); controls(true);
  });
  q('.full').addEventListener('click', () => { area = null; updateBox(); showError(''); controls(true); });
  q('.other').addEventListener('click', async () => { cleanup(); await chrome.runtime.sendMessage({ type: 'screen-options' }); });
  q('.close').addEventListener('click', cleanup);
  function key(event) { if (event.key === 'Escape') cleanup(); }
  function resized() { if (mode === 'select' && area) { area = null; updateBox(); controls(false); showError('The window changed size. Draw the area again.'); } }
  window.addEventListener('keydown', key); window.addEventListener('resize', resized);
  start.addEventListener('click', async () => {
    const value = q('input[type=number]').value, duration = value ? Number(value) : 0;
    if (value && (!Number.isInteger(duration) || duration < 1 || duration > 86400)) { showError('Enter a whole number from 1 to 86400 seconds, or leave it blank.'); return; }
    const selected = area ? { x: area.x / innerWidth, y: area.y / innerHeight, w: area.w / innerWidth, h: area.h / innerHeight } : null;
    busy = true; host.style.visibility = 'hidden';
    await new Promise(resolve => setTimeout(resolve, 150));
    try {
      const result = await chrome.runtime.sendMessage({ type: 'frame-start', area: selected, duration, audio: q('input[type=checkbox]').checked });
      if (!result?.ok) throw new Error(result?.error || 'Could not start recording.');
      cleanup();
    } catch (failure) { busy = false; host.style.visibility = 'visible'; showError(failure.message); }
  });
  stop.addEventListener('click', async () => { showError(''); const result = await chrome.runtime.sendMessage({ type: 'frame-stop' }); if (!result?.ok) showError(result?.error || 'Could not stop recording.'); else { hint.textContent = 'Saving recording…'; stop.disabled = true; } });
  retry.addEventListener('click', async () => { showError(''); const result = await chrome.runtime.sendMessage({ type: 'frame-retry' }); if (!result?.ok) showError(result?.error || 'Could not save recording.'); });
  function showState(state) {
    if (state.status === 'idle') { if (mode === 'live') cleanup(); return; }
    mode = 'live'; host.classList.add('live'); surface.style.pointerEvents = 'none'; box.style.display = 'none';
    q('.full').hidden = q('.other').hidden = q('.duration').hidden = q('.audio').hidden = start.hidden = true;
    stop.hidden = state.status !== 'recording'; retry.hidden = state.status !== 'save-error';
    hint.textContent = state.status === 'recording' ? 'Recording in progress' : state.status === 'save-error' ? 'Download failed' : 'Saving recording…';
    showError(state.error || '');
  }
  function onMessage(message, sender) {
    if (sender.id !== chrome.runtime.id) return;
    if (message.type === 'frame-open') showState(message.state);
    if (message.type === 'frame-state' && !busy) showState(message);
  }
  chrome.runtime.onMessage.addListener(onMessage);
  window.__frameSelection = true;
})();
