let status = 'idle', source, output, recorder, audioContext, timer, drawTimer, chunks = [], savedUrl, filename, lastError = '';
const notify = (value, error = '') => { status = value; lastError = error; chrome.runtime.sendMessage({ type: 'recorder-state', status, error }).catch(() => {}); };
function release() {
  clearTimeout(timer); clearInterval(drawTimer);
  if (output && output !== source) output.getVideoTracks().forEach(t => t.stop());
  if (source) source.getTracks().forEach(t => { t.onended = null; t.stop(); });
  if (audioContext) audioContext.close().catch(() => {});
  source = output = audioContext = null;
}
async function start(message) {
  if (status !== 'idle') throw new Error('A recording is already active.');
  notify('starting');
  try {
    const mandatory = { chromeMediaSource: 'tab', chromeMediaSourceId: message.streamId };
    source = await navigator.mediaDevices.getUserMedia({ video: { mandatory }, audio: message.audio ? { mandatory } : false });
    if (message.audio && source.getAudioTracks().length) {
      audioContext = new AudioContext();
      audioContext.createMediaStreamSource(source).connect(audioContext.destination);
    }
    output = source;
    if (message.area) {
      const video = document.createElement('video'); video.muted = true; video.srcObject = source; await video.play();
      const a = message.area;
      const x = Math.round(a.x * video.videoWidth), y = Math.round(a.y * video.videoHeight);
      const w = Math.max(1, Math.min(video.videoWidth - x, Math.round(a.w * video.videoWidth)));
      const h = Math.max(1, Math.min(video.videoHeight - y, Math.round(a.h * video.videoHeight)));
      const canvas = document.createElement('canvas'); canvas.width = w; canvas.height = h;
      const context = canvas.getContext('2d');
      const draw = () => { if (video.readyState >= 2) context.drawImage(video, x, y, w, h, 0, 0, w, h); };
      draw(); drawTimer = setInterval(draw, 1000 / 30);
      output = canvas.captureStream(30);
      source.getAudioTracks().forEach(t => output.addTrack(t));
    }
    chunks = [];
    const type = ['video/webm;codecs=vp8,opus', 'video/webm;codecs=vp9,opus', 'video/webm'].find(t => MediaRecorder.isTypeSupported(t));
    recorder = new MediaRecorder(output, type ? { mimeType: type } : undefined);
    recorder.ondataavailable = event => { if (event.data.size) chunks.push(event.data); };
    recorder.onerror = event => { lastError = event.error?.message || 'Recording failed'; };
    recorder.onstop = save;
    source.getVideoTracks()[0].onended = stop;
    filename = `frame-${new Date().toISOString().replace(/[:.]/g, '-')}.webm`;
    recorder.start(1000);
    if (message.duration) timer = setTimeout(stop, message.duration * 1000);
    notify('recording');
    return { ok: true };
  } catch (error) { release(); notify('idle'); throw error; }
}
function stop() {
  if (recorder && recorder.state !== 'inactive') { notify('saving'); clearTimeout(timer); clearInterval(drawTimer); recorder.stop(); }
  return { ok: true };
}
async function download() {
  try {
    const result = await chrome.runtime.sendMessage({ type: 'download-video', url: savedUrl, filename });
    if (!result.ok) throw new Error(result.error);
    URL.revokeObjectURL(savedUrl); savedUrl = null;
    notify('idle');
    return { ok: true };
  } catch (error) { notify('save-error', error.message); return { ok: false, error: error.message }; }
}
async function save() {
  release();
  const blob = new Blob(chunks, { type: recorder.mimeType || 'video/webm' }); chunks = [];
  if (!blob.size) { notify('save-error', lastError || 'No video was captured. Try recording again.'); return; }
  if (savedUrl) URL.revokeObjectURL(savedUrl);
  savedUrl = URL.createObjectURL(blob);
  await download();
}
chrome.runtime.onMessage.addListener((message, sender, respond) => {
  if (message.target !== 'recorder') return;
  if (message.type === 'state') { respond({ status, error: lastError }); return; }
  if (message.type === 'stop') { respond(stop()); return; }
  if (message.type === 'retry') {
    if (!savedUrl) { const error = lastError; notify('idle'); respond({ ok: false, error }); return; }
    download().then(respond); return true;
  }
  if (message.type === 'start') { start(message).then(respond, error => respond({ ok: false, error: error.message })); return true; }
});
