const assert = require('node:assert/strict');
const fs = require('node:fs');
const vm = require('node:vm');
class Element {
  constructor(tag = 'div') { this.tagName = tag.toUpperCase(); this.children = []; this.attributes = {}; this.events = {}; this.classList = { add() {}, remove() {}, toggle() {} }; }
  append(...children) { this.children.push(...children.flatMap(child => child.fragment ? child.children : [child])); }
  replaceChildren(...children) { this.children = children; }
  addEventListener(name, fn) { this.events[name] = fn; }
  setAttribute(name, value) { this.attributes[name] = value; }
  getAttribute(name) { return this.attributes[name]; }
  click() { if (this.events.click) this.events.click(); }
}
const elements = Object.fromEntries(['folder','posts','status','intro','choose','change-folder'].map(id => [id, new Element()]));
const revoked = [];
const context = { document: { querySelector: selector => elements[selector.slice(1)], createElement: tag => new Element(tag), createDocumentFragment: () => Object.assign(new Element(), { fragment: true }) }, URL: { createObjectURL: file => `blob:${file.name}`, revokeObjectURL: url => revoked.push(url) }, window: {}, console };
vm.createContext(context); vm.runInContext(fs.readFileSync('app.js','utf8'), context);
const files = [ {name:'clip-10.mp4',type:'video/mp4',webkitRelativePath:'Photos/clip-10.mp4'}, {name:'photo_2.jpg',type:'image/jpeg',webkitRelativePath:'Photos/photo_2.jpg'}, {name:'notes.txt',type:'text/plain',webkitRelativePath:'Photos/notes.txt'} ];
context.render(files);
assert.equal(elements.posts.children.length, 2);
assert.equal(elements.status.textContent, 'Photos · 2 files');
const videoPost = elements.posts.children[0];
assert.equal(videoPost.children[1].textContent, 'clip 10');
assert.equal(videoPost.children[2].children[0].tagName, 'VIDEO');
assert.equal(videoPost.children[2].children[0].controls, true);
const vote = videoPost.children[3].children[0]; vote.click(); assert.equal(vote.getAttribute('aria-pressed'),'true');
context.render([{name:'readme.txt',type:'text/plain',webkitRelativePath:'Empty/readme.txt'}]);
assert.match(elements.status.textContent, /No supported/); assert.equal(elements.posts.children.length, 0); assert.equal(revoked.length, 2);
console.log('Feed checks passed: media filtering, titles, video controls, voting, empty folder and cleanup.');
