(() => {
  const videoInput = document.querySelector('#video-input');
  const musicInput = document.querySelector('#music-input');
  const clipList = document.querySelector('#clip-list');
  const dropzone = document.querySelector('#video-dropzone');
  const renderButton = document.querySelector('#render-button');
  const resultPanel = document.querySelector('#result-panel');
  const prompt = document.querySelector('#prompt');
  let clips = [];
  let music = null;
  let style = 'auto';
  let pollTimer;
  const formatBytes = n => n < 1024 * 1024 ? `${Math.max(1, Math.round(n / 1024))} KB` : `${(n / 1024 / 1024).toFixed(1)} MB`;
  const formatTime = n => Number.isFinite(n) ? `${Math.floor(n / 60)}:${String(Math.floor(n % 60)).padStart(2, '0')}` : 'Video';

  function updateClips() {
    document.querySelector('#clip-count').textContent = `${clips.length} clip${clips.length === 1 ? '' : 's'}`;
    clipList.replaceChildren();
    clips.forEach((file, index) => {
      const row = document.createElement('div'); row.className = 'clip-item';
      const thumb = document.createElement('video'); thumb.className = 'clip-thumb'; thumb.muted = true; thumb.src = URL.createObjectURL(file);
      const info = document.createElement('div'); info.className = 'clip-info';
      const name = document.createElement('b'); name.textContent = file.name;
      const meta = document.createElement('small'); meta.textContent = `${formatBytes(file.size)} · ${formatTime(file.duration)}`;
      info.append(name, meta);
      const remove = document.createElement('button'); remove.className = 'remove-clip'; remove.type = 'button'; remove.setAttribute('aria-label', `Remove ${file.name}`); remove.textContent = '×';
      remove.addEventListener('click', () => { clips.splice(index, 1); updateClips(); });
      row.append(thumb, info, remove); clipList.append(row);
      thumb.addEventListener('loadedmetadata', () => { file.duration = thumb.duration; meta.textContent = `${formatBytes(file.size)} · ${formatTime(file.duration)}`; }, { once: true });
    });
  }
  function addFiles(files) {
    const incoming = Array.from(files).filter(f => f.type.startsWith('video/'));
    if (clips.length + incoming.length > 10) { alert('You can use up to 10 clips per edit.'); return; }
    clips.push(...incoming); updateClips();
  }
  videoInput.addEventListener('change', () => { addFiles(videoInput.files); videoInput.value = ''; });
  for (const event of ['dragenter', 'dragover']) dropzone.addEventListener(event, e => { e.preventDefault(); dropzone.classList.add('dragging'); });
  for (const event of ['dragleave', 'drop']) dropzone.addEventListener(event, e => { e.preventDefault(); dropzone.classList.remove('dragging'); });
  dropzone.addEventListener('drop', e => addFiles(e.dataTransfer.files));
  musicInput.addEventListener('change', () => { music = musicInput.files[0] || null; document.querySelector('#music-label').firstChild.textContent = music ? music.name : 'Choose audio'; });
  prompt.addEventListener('input', () => document.querySelector('#char-count').textContent = `${prompt.value.length} / 500`);
  document.querySelectorAll('.preset').forEach(button => button.addEventListener('click', () => {
    document.querySelectorAll('.preset').forEach(item => item.classList.toggle('selected', item === button)); style = button.dataset.style;
  }));
  function showError(message) {
    clearTimeout(pollTimer); renderButton.disabled = false;
    document.querySelector('#job-status').textContent = 'ERROR';
    document.querySelector('#job-status').style.color = 'var(--pink)';
    document.querySelector('#job-message').textContent = message;
    document.querySelector('#progress-wrap').hidden = false;
  }
  function showPlan(plan) {
    if (!plan) return;
    const container = document.querySelector('#plan-content'); container.replaceChildren();
    if (typeof plan === 'string') { const p = document.createElement('p'); p.textContent = plan; container.append(p); }
    else if (Array.isArray(plan)) { const list = document.createElement('ol'); plan.forEach(item => { const li = document.createElement('li'); li.textContent = typeof item === 'string' ? item : JSON.stringify(item); list.append(li); }); container.append(list); }
    else { [plan.name, plan.reason, `${plan.shots.length} shots from ${plan.clipCount} clip${plan.clipCount === 1 ? '' : 's'} · ${plan.duration.toFixed(1)} seconds`].forEach(value => { const p = document.createElement('p'); p.textContent = value; container.append(p); }); }
    document.querySelector('#plan').hidden = false;
  }
  async function poll(id) {
    try {
      const response = await fetch(`/api/jobs/${encodeURIComponent(id)}`);
      if (!response.ok) throw new Error(`Could not check render status (${response.status}).`);
      const job = await response.json();
      document.querySelector('#job-status').textContent = String(job.status || 'working').toUpperCase();
      document.querySelector('#job-message').textContent = job.message || 'Cutting your clips…';
      const progress = Math.max(0, Math.min(100, Number(job.progress) || 0));
      document.querySelector('#progress-value').textContent = `${progress}%`;
      document.querySelector('#progress-bar').style.width = `${progress}%`;
      if (job.plan) showPlan(job.plan);
      if (job.error || ['error', 'failed'].includes(String(job.status).toLowerCase())) return showError(job.error || job.message || 'The edit could not be rendered.');
      if (job.output || String(job.status).toLowerCase() === 'complete') {
        if (!job.output) return showError('The render completed without an output URL.');
        document.querySelector('#progress-value').textContent = '100%'; document.querySelector('#progress-bar').style.width = '100%';
        const output = document.querySelector('#output'); output.replaceChildren();
        const video = document.createElement('video'); video.src = job.output; video.controls = true; video.playsInline = true;
        const link = document.createElement('a'); link.href = job.output; link.download = ''; link.textContent = 'Download your edit ↗';
        output.append(video, link); output.hidden = false; renderButton.disabled = false; return;
      }
      pollTimer = setTimeout(() => poll(id), 1200);
    } catch (error) { showError(error.message || 'Unable to reach the render service.'); }
  }
  renderButton.addEventListener('click', async () => {
    if (!clips.length) { resultPanel.hidden = false; showError('Add at least one video clip to get started.'); return; }
    renderButton.disabled = true; resultPanel.hidden = false;
    document.querySelector('#progress-wrap').hidden = false; document.querySelector('#plan').hidden = true; document.querySelector('#output').hidden = true;
    document.querySelector('#job-status').textContent = 'PREPARING'; document.querySelector('#job-status').style.color = '';
    document.querySelector('#job-message').textContent = 'Sending your clips…'; document.querySelector('#progress-value').textContent = '0%'; document.querySelector('#progress-bar').style.width = '0%';
    const data = new FormData(); clips.forEach(file => data.append('clips', file)); if (music) data.append('music', music); data.append('prompt', prompt.value.trim()); data.append('style', style);
    try {
      const response = await fetch('/api/render', { method: 'POST', body: data });
      const body = await response.json().catch(() => ({}));
      if (!response.ok) throw new Error(body.error || `Render request failed (${response.status}).`);
      if (!body.id) throw new Error('The render service did not return a job ID.');
      poll(body.id);
    } catch (error) { showError(error.message || 'Unable to start the render.'); }
  });
  document.querySelector('#reset-button').addEventListener('click', () => { clearTimeout(pollTimer); resultPanel.hidden = true; renderButton.disabled = false; });
  document.querySelector('.help').addEventListener('click', () => alert('Cutlab makes a local vertical edit from your clips. Add your own audio, or use the simple generated soundtrack. Original clip audio is muted. Use music and footage you have the rights to share.'));
  fetch('/api/styles').then(r => { if (!r.ok) throw new Error(); return r.json(); }).then(styles => {
    if (!Array.isArray(styles)) return;
    const ids = styles.map(item => typeof item === 'string' ? item : item.id);
    document.querySelectorAll('.preset').forEach(button => { if (button.dataset.style !== 'auto' && !ids.includes(button.dataset.style)) { button.disabled = true; button.title = 'Unavailable'; } });
  }).catch(() => {});
})();
