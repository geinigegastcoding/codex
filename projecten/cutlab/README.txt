CUTLAB — local video editing experiment

Requirements: Node.js 18 or later, FFmpeg and ffprobe available on PATH.
In this folder run: npm install
Then run: npm start
Open http://127.0.0.1:4177

Choose up to 10 video clips, describe the atmosphere, optionally add your own music, and render. The app creates a 540 x 960 MP4 on your computer. Without uploaded music it synthesizes a simple original backing sound. Original clip audio is currently muted. Use media you have permission to use; popular songs may be subject to platform and copyright restrictions.

Outputs are saved in data/outputs. Temporary uploads are removed after rendering. The app listens only on localhost; do not expose it to the internet. This is an early prototype: it does not analyze clip content, search the web, detect beats, or include a licensed music/stock library yet.

Run npm test for planner tests.
