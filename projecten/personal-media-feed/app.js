const input = document.querySelector('#folder');
const posts = document.querySelector('#posts');
const status = document.querySelector('#status');
const intro = document.querySelector('#intro');
let urls = [];

function icon(name) { return `<i data-lucide="${name}"></i>`; }
function titleFor(name) { return name.replace(/\.[^.]+$/, '').replace(/[_-]+/g, ' ').trim() || name; }
function render(files) {
  const media = Array.from(files).filter(file => file.type.startsWith('image/') || file.type.startsWith('video/'))
    .sort((a, b) => (a.webkitRelativePath || a.name).localeCompare(b.webkitRelativePath || b.name, undefined, { numeric: true, sensitivity: 'base' }));
  urls.forEach(URL.revokeObjectURL); urls = [];
  posts.replaceChildren(); intro.classList.add('hidden'); status.classList.remove('hidden');
  if (!media.length) { status.textContent = 'No supported photos or videos found. Choose another folder.'; return; }
  const root = media[0].webkitRelativePath.split('/')[0] || 'Your folder';
  status.textContent = `${root} · ${media.length} ${media.length === 1 ? 'file' : 'files'}`;
  const fragment = document.createDocumentFragment();
  for (const file of media) {
    const url = URL.createObjectURL(file); urls.push(url);
    const article = document.createElement('article'); article.className = 'post';
    const meta = document.createElement('div'); meta.className = 'meta';
    const avatar = document.createElement('span'); avatar.className = 'avatar'; avatar.innerHTML = icon('image');
    const source = document.createElement('span');
    const path = file.webkitRelativePath.split('/'); path.pop(); source.textContent = `r/${path.join(' / ') || 'Your feed'}`;
    meta.append(avatar, source);
    const title = document.createElement('h2'); title.textContent = titleFor(file.name);
    const box = document.createElement('div'); box.className = 'media';
    const element = document.createElement(file.type.startsWith('video/') ? 'video' : 'img');
    element.src = url;
    if (element.tagName === 'VIDEO') { element.controls = true; element.preload = 'metadata'; element.playsInline = true; }
    else { element.loading = 'lazy'; element.alt = title.textContent; }
    element.addEventListener('error', () => { box.replaceChildren(); const message = document.createElement('p'); message.className = 'error'; message.textContent = `Can't display ${file.name}. This format may not be supported by your browser.`; box.append(message); });
    box.append(element);
    const actions = document.createElement('div'); actions.className = 'actions';
    const like = document.createElement('button'); like.type = 'button'; like.className = 'pill'; like.setAttribute('aria-pressed','false'); like.innerHTML = `${icon('arrow-big-up')} <span>Upvote</span>`;
    like.addEventListener('click', () => { const active = like.getAttribute('aria-pressed') !== 'true'; like.setAttribute('aria-pressed', String(active)); like.classList.toggle('liked', active); });
    actions.append(like); article.append(meta, title, box, actions); fragment.append(article);
  }
  posts.append(fragment); if (window.lucide) lucide.createIcons({ attrs: { class: 'icon' } });
}
document.querySelector('#choose').addEventListener('click', () => input.click());
document.querySelector('#change-folder').addEventListener('click', () => input.click());
input.addEventListener('change', () => { if (input.files.length) render(input.files); input.value = ''; });
if (window.lucide) lucide.createIcons({ attrs: { class: 'icon' } });

