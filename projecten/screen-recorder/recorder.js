const $ = id => document.getElementById(id);
const video = $('video');
const overlay = $('selection');
const ctx = overlay.getContext('2d');
let source, recorder, chunks = [], region, startPoint, timer, drawTimer, outputStream, startedAt;
let saving = false;
let lastActive = false;

function say(message = '') { $('message').textContent = message; }
function regionMode() { return document.querySelector('input[name="area"]:checked').value === 'region'; }
function update() {
  const active = saving || (recorder && recorder.state !== 'inactive');
  if (!!active !== lastActive) {
    lastActive = !!active;
    chrome.runtime.sendMessage({ type: 'frame-state', active: lastActive }).catch(() => {});
  }
  document.body.classList.toggle('recording', !!active);
  $('record').hidden = !!active;
  $('stop').hidden = !active;
  $('record').disabled = !source || (regionMode() && !region) || saving;
  $('choose').disabled = !!active || saving;
  $('duration').disabled = !!active || saving;
  $('audio').disabled = !!active || saving;
  document.querySelectorAll('input[name="area"]').forEach(input => { input.disabled = !!active || saving; });
  $('status').classList.toggle('live', !!active);
  $('status').innerHTML = `<span></span>${active ? 'Recording' : 'Ready to capture'}`;
  $('areaHelp').textContent = regionMode() ? 'Drag across the preview to select an area.' : 'Record the entire shared source.';
  $('hint').textContent = !source ? 'Select a source to get started' : regionMode() ? 'Drag to draw a new selection' : 'Your full source will be recorded';
  overlay.style.cursor = regionMode() && !active ? 'crosshair' : 'default';
  paint();
}
function paint() {
  ctx.clearRect(0, 0, overlay.width, overlay.height);
  if (!regionMode() || !region) return;
  const { x, y, w, h } = region;
  ctx.fillStyle = 'rgba(12, 30, 20, .48)';
  ctx.fillRect(0, 0, overlay.width, overlay.height);
  ctx.clearRect(x, y, w, h);
  ctx.strokeStyle = '#ffffff'; ctx.lineWidth = 2; ctx.setLineDash([6, 4]);
  ctx.strokeRect(x + 1, y + 1, w - 2, h - 2); ctx.setLineDash([]);
  const text = `${Math.round(w / overlay.width * video.videoWidth)} x ${Math.round(h / overlay.height * video.videoHeight)}`;
  ctx.font = '12px Segoe UI'; const labelWidth = ctx.measureText(text).width + 16;
  ctx.fillStyle = '#183528'; ctx.fillRect(x, Math.max(0, y - 24), labelWidth, 22);
  ctx.fillStyle = '#fff'; ctx.fillText(text, x + 8, Math.max(15, y - 9));
}
function resizeOverlay() {
  if (!source || !video.clientWidth) return;
  const oldW = overlay.width, oldH = overlay.height;
  overlay.width = video.clientWidth; overlay.height = video.clientHeight;
  if (region && oldW && oldH) region = { x: region.x * overlay.width / oldW, y: region.y * overlay.height / oldH, w: region.w * overlay.width / oldW, h: region.h * overlay.height / oldH };
  paint();
}
function point(event) {
  const r = overlay.getBoundingClientRect();
  return { x: Math.max(0, Math.min(overlay.width, event.clientX - r.left)), y: Math.max(0, Math.min(overlay.height, event.clientY - r.top)) };
}
overlay.addEventListener('pointerdown', event => {
  if (!source || !regionMode() || (recorder && recorder.state !== 'inactive')) return;
  startPoint = point(event); region = null; overlay.setPointerCapture(event.pointerId); update();
});
overlay.addEventListener('pointermove', event => {
  if (!startPoint) return;
  const p = point(event);
  region = { x: Math.min(p.x, startPoint.x), y: Math.min(p.y, startPoint.y), w: Math.abs(p.x - startPoint.x), h: Math.abs(p.y - startPoint.y) };
  paint();
});
overlay.addEventListener('pointerup', () => {
  if (!startPoint) return;
  startPoint = null;
  if (!region || region.w < 10 || region.h < 10) { region = null; say('Draw an area at least 10 pixels wide and tall.'); } else say();
  update();
});
overlay.addEventListener('pointercancel', () => { startPoint = null; region = null; update(); });
window.addEventListener('resize', resizeOverlay);
document.querySelectorAll('input[name="area"]').forEach(input => input.addEventListener('change', () => { say(); update(); }));
$('audio').addEventListener('change', () => {
  if (source && !(recorder && recorder.state !== 'inactive')) {
    releaseSource(); say('Choose your source again to apply the audio setting.');
  }
});
function releaseSource() {
  if (source) source.getTracks().forEach(track => { track.onended = null; track.stop(); });
  source = null; video.srcObject = null; region = null;
  $('videoWrap').hidden = true; $('empty').hidden = false;
  $('sourceTitle').textContent = 'Choose what to share'; $('dimensions').textContent = 'No source selected';
  update();
}
$('choose').addEventListener('click', async () => {
  if (recorder && recorder.state !== 'inactive') return;
  try {
    const next = await navigator.mediaDevices.getDisplayMedia({ video: { frameRate: 30 }, audio: $('audio').checked, systemAudio: 'include' });
    releaseSource(); source = next; video.srcObject = source;
    $('videoWrap').hidden = false; $('empty').hidden = true;
    await video.play(); resizeOverlay();
    const track = source.getVideoTracks()[0];
    track.onended = () => { if (recorder && recorder.state !== 'inactive') stop(); else releaseSource(); };
    $('sourceTitle').textContent = 'Source selected';
    $('dimensions').textContent = `${video.videoWidth} x ${video.videoHeight}`;
    say($('audio').checked && !source.getAudioTracks().length ? 'No audio was shared. Re-select the source and enable share audio in the browser picker, if available.' : '');
    update();
  } catch (error) { say(error.name === 'NotAllowedError' ? 'Screen sharing was canceled or blocked. Try again, or try another website.' : `Could not share this source: ${error.message}`); }
});
$('record').addEventListener('click', () => {
  if (!source || saving) return;
  const duration = $('duration').value;
  if (duration && (!Number.isInteger(Number(duration)) || Number(duration) < 1 || Number(duration) > 86400)) { say('Enter a whole number between 1 and 86400 seconds, or leave it empty.'); return; }
  try {
    chunks = []; outputStream = source;
    if (regionMode()) {
      if (!region) return;
      const rect = { x: Math.round(region.x / overlay.width * video.videoWidth), y: Math.round(region.y / overlay.height * video.videoHeight), w: Math.round(region.w / overlay.width * video.videoWidth), h: Math.round(region.h / overlay.height * video.videoHeight) };
      const canvas = document.createElement('canvas'); canvas.width = rect.w; canvas.height = rect.h;
      const output = canvas.getContext('2d');
      const draw = () => { if (video.readyState >= 2) output.drawImage(video, rect.x, rect.y, rect.w, rect.h, 0, 0, rect.w, rect.h); };
      draw(); drawTimer = setInterval(draw, 1000 / 30);
      outputStream = canvas.captureStream(30);
      source.getAudioTracks().forEach(track => outputStream.addTrack(track));
    }
    const mimeType = ['video/webm;codecs=vp8,opus', 'video/webm;codecs=vp9,opus', 'video/webm'].find(type => MediaRecorder.isTypeSupported(type));
    recorder = new MediaRecorder(outputStream, mimeType ? { mimeType } : undefined);
    recorder.ondataavailable = event => { if (event.data.size) chunks.push(event.data); };
    recorder.onerror = event => say(`Recording failed: ${event.error?.message || 'unknown error'}. Any captured video will be saved if possible.`);
    recorder.onstop = save;
    recorder.start(1000); startedAt = Date.now();
    if (duration) timer = setTimeout(stop, Number(duration) * 1000);
    say(regionMode() ? 'Keep this page visible for a smooth selected-area recording. Stop and save before leaving this page.' : 'Recording in progress. Stop and save before leaving this page.');
    update();
  } catch (error) { clearInterval(drawTimer); if (outputStream && outputStream !== source) outputStream.getVideoTracks().forEach(track => track.stop()); say(`Could not start recording: ${error.message}`); update(); }
});
function stop() {
  if (!recorder || recorder.state === 'inactive') return;
  saving = true; clearTimeout(timer); clearInterval(drawTimer);
  recorder.stop(); update();
}
$('stop').addEventListener('click', stop);
chrome.runtime.onMessage.addListener(message => { if (message.type === 'stop') stop(); });
function save() {
  if (outputStream && outputStream !== source) outputStream.getVideoTracks().forEach(track => track.stop());
  const blob = new Blob(chunks, { type: recorder.mimeType || 'video/webm' });
  if (blob.size) {
    const url = URL.createObjectURL(blob); const a = document.createElement('a');
    a.href = url; a.download = `frame-${new Date(startedAt).toISOString().replace(/[:.]/g, '-')}.webm`; a.click();
    setTimeout(() => URL.revokeObjectURL(url), 60000);
    say('Download started. Check your browser downloads.');
  } else say('No video was captured. Please try again.');
  chunks = []; saving = false; releaseSource();
}
window.addEventListener('beforeunload', event => { if (saving || (recorder && recorder.state !== 'inactive')) { event.preventDefault(); event.returnValue = ''; } });
chrome.runtime.sendMessage({ type: 'frame-ready' }).catch(() => {});
update();

