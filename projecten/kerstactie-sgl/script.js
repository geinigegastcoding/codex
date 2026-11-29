const snow = document.querySelector('#snow');
let last = 0;
window.addEventListener('scroll', () => {
  if (matchMedia('(prefers-reduced-motion: reduce)').matches || Date.now() - last < 140) return;
  last = Date.now();
  for (let i = 0; i < 2; i++) {
    const flake = document.createElement('span');
    const size = 3 + Math.random() * 5;
    flake.className = 'flake';
    flake.style.cssText = `left:${Math.random() * 100}%;width:${size}px;height:${size}px;--drift:${Math.random() * 100 - 50}px;animation-duration:${4 + Math.random() * 3}s`;
    snow.appendChild(flake);
    flake.addEventListener('animationend', () => flake.remove());
  }
}, { passive: true });
