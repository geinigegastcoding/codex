const test = require('node:test');
const assert = require('node:assert/strict');
const {chooseStyle,makePlan} = require('../engine');

test('the requested atmosphere changes the pacing and treatment', () => {
  const clips=[{duration:5}];
  const leader=makePlan(clips,'a politician with aura','auto');
  const sports=makePlan(clips,'football training hype','auto');
  assert.equal(leader.style,'political');
  assert.equal(sports.style,'sport');
  assert.ok(sports.shots.length > leader.shots.length);
  assert.ok(leader.shots.every(s => s.start >= 0 && s.start+s.duration <= 5.00001));
});
test('explicit style overrides the prompt and multiple clips contribute', () => {
  assert.equal(chooseStyle('sports','nostalgia'),'nostalgia');
  const plan=makePlan([{duration:4},{duration:4}], '','cinematic');
  assert.ok(plan.shots.some(s=>s.clip===0));
  assert.ok(plan.shots.some(s=>s.clip===1));
});
test('very short clips never ask ffmpeg to read past their end', () => {
  const clips=[{duration:.3},{duration:.5}];
  const plan=makePlan(clips,'aura','auto');
  for (const shot of plan.shots) assert.ok(shot.start+shot.duration <= clips[shot.clip].duration+1e-8);
});
