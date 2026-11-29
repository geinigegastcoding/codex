# Frame screen recorder

## Install or update

1. Open `chrome://extensions` in Chrome or `edge://extensions` in Edge and turn on **Developer mode**.
2. Select **Load unpacked** and choose this folder. If Frame is already installed, click its reload button and accept the new capture and downloads permissions if prompted, then refresh the website.
3. Pin **Frame** in the extensions menu. Chrome or Edge 116 or later is required.

## Record a tab

1. Open a normal website and click the Frame icon. Immediately drag a rectangle on the page. Drag the box to move it, use the handles to resize it, draw a new rectangle outside it, or click **Full tab**. Focus the box and use arrow keys to move it by one pixel; hold Shift with an arrow key to resize its bottom or right edge.
2. Set a duration in seconds or leave it blank, and turn on **Tab audio** if wanted. Click **Start recording**.
3. Stop using **Ctrl+Shift+9** (Mac: **Command+Shift+9**), or click Frame again and select **Stop & save**. The WebM file is downloaded using your browser's download settings.

The selected box refers to the visible content of the tab, not the browser toolbar or desktop. The recording continues across page navigation in the same tab. Closing the tab ends and saves it. If the tab or window changes size, the recorded area may shift. Some browsers may throttle rendering in a background tab. The extension icon shows **REC** while recording; clicking it provides the stop control. You can change the keyboard shortcut on the browser's extension shortcuts page.

## Record a screen or window

Click **Screen or window** on the selection toolbar to open the source picker and preview. Enable audio before choosing the source and select **Share audio** in the browser picker if available. Draw the region on the preview or select the full source. This older screen/window mode belongs to the page where it is opened: stop and save before refreshing or leaving that page. Keep that page and the panel visible for smooth cropped recordings. The panel will appear in a screen or window recording if it is visible in the selected source.

The browser blocks extensions on settings pages, the extension store and some other restricted pages. Audio captures the shared tab or source, not microphone narration. Recording data remains on your computer, and videos are held in memory until saved.

To run the background concurrency and stop-shortcut check, run `node tests/background.test.cjs` in this folder.
