const { spawn } = require('node:child_process');
const fs = require('node:fs/promises');
const path = require('node:path');

const STYLES = {
  political: { name: 'Power & presence', words: ['politic', 'president', 'leader', 'aura', 'power', 'speech', 'napoleon'], pace: 1.65, saturation: .78, contrast: 1.17, brightness: -.025, tone: 110 },
  nostalgia: { name: 'Memory lane', words: ['nostalg', 'memory', 'memories', 'old', 'retro', 'sad', 'remember'], pace: 2.1, saturation: .75, contrast: 1.03, brightness: .025, tone: 146 },
  sport: { name: 'Game day', words: ['sport', 'football', 'soccer', 'basketball', 'gym', 'athlete', 'hype', 'training'], pace: .85, saturation: 1.2, contrast: 1.2, brightness: -.015, tone: 82 },
  cinematic: { name: 'Cinema', words: ['cinema', 'film', 'epic', 'dramatic', 'movie'], pace: 1.45, saturation: .9, contrast: 1.13, brightness: -.02, tone: 98 }
};
function chooseStyle(prompt, requested) {
  if (STYLES[requested]) return requested;
  const text = (prompt || '').toLowerCase();
  let best = 'cinematic', score = 0;
  for (const [key, style] of Object.entries(STYLES)) {
    const count = style.words.filter(word => text.includes(word)).length;
    if (count > score) { best = key; score = count; }
  }
  return best;
}
function makePlan(clips, prompt, requested) {
  const key = chooseStyle(prompt, requested), style = STYLES[key];
  const total = clips.reduce((sum, c) => sum + c.duration, 0);
  const target = Math.min(18, Math.max(3, total));
  const count = Math.min(12, Math.max(2, Math.round(target / style.pace)));
  const duration = target / count;
  const shots = Array.from({length: count}, (_, i) => {
    const clip = clips[i % clips.length];
    const span = Math.min(duration, clip.duration);
    const maxStart = Math.max(0, clip.duration - span);
    return { clip: i % clips.length, start: maxStart * ((i * .381966) % 1), duration: span, zoom: 1.025 + (i % 3) * .025 };
  });
  return { style: key, name: style.name, reason: requested && STYLES[requested] ? 'Chosen by you' : `Matched to your prompt: ${prompt || 'cinematic default'}`, shots, duration: shots.reduce((a,s)=>a+s.duration, 0), clipCount: clips.length };
}
function run(command, args) {
  return new Promise((resolve, reject) => {
    const proc = spawn(command, args, { windowsHide: true }); let stderr = '';
    proc.stderr.on('data', chunk => { stderr = (stderr + chunk).slice(-12000); });
    proc.on('error', reject); proc.on('close', code => code === 0 ? resolve() : reject(new Error(`${command} failed (${code}): ${stderr.slice(-1200)}`)));
  });
}
function probe(file) {
  return new Promise((resolve, reject) => {
    const p = spawn('ffprobe', ['-v','error','-show_entries','format=duration:stream=codec_type','-of','json',file], {windowsHide:true}); let out='', err='';
    p.stdout.on('data', x => out += x); p.stderr.on('data', x => err += x); p.on('error', reject);
    p.on('close', code => { try { if (code) throw Error(err); const x=JSON.parse(out); const duration=Number(x.format.duration); if (!x.streams.some(s=>s.codec_type==='video') || !Number.isFinite(duration) || duration < .25) throw Error('Clip must contain at least 0.25 seconds of video'); resolve({duration}); } catch(e) {reject(e);} });
  });
}
async function render(clips, music, prompt, requested, dir, output, progress = () => {}) {
  const meta = [];
  for (const file of clips) meta.push(await probe(file));
  const plan = makePlan(meta, prompt, requested); const style=STYLES[plan.style];
  const parts=[];
  for (let i=0;i<plan.shots.length;i++) {
    const shot=plan.shots[i], part=path.join(dir, `part${i}.mp4`); parts.push(part);
    const z=shot.zoom.toFixed(3);
    const vf=`scale=540:960:force_original_aspect_ratio=increase,crop=540:960,setsar=1,fps=30,zoompan=z='min(${z}+on*0.00045,1.12)':d=1:s=540x960:fps=30,eq=contrast=${style.contrast}:saturation=${style.saturation}:brightness=${style.brightness},format=yuv420p`;
    await run('ffmpeg',['-hide_banner','-loglevel','error','-y','-ss',String(shot.start),'-i',clips[shot.clip],'-t',String(shot.duration),'-an','-vf',vf,'-c:v','libx264','-preset','veryfast','-crf','20',part]);
    progress(Math.round((i+1)/plan.shots.length*75), `Cutting shot ${i+1} of ${plan.shots.length}`, plan);
  }
  const list=path.join(dir,'concat.txt'); await fs.writeFile(list, parts.map(p=>`file '${path.resolve(p).replace(/\\/g,'/').replace(/'/g,"'\\''")}'`).join('\n'));
  const joined=path.join(dir,'joined.mp4');
  await run('ffmpeg',['-hide_banner','-loglevel','error','-y','-f','concat','-safe','0','-i',list,'-c','copy',joined]);
  const d=plan.duration.toFixed(3); const fadeOut=Math.max(0,plan.duration-1).toFixed(3);
  const args=['-hide_banner','-loglevel','error','-y','-i',joined];
  if (music) args.push('-stream_loop','-1','-i',music);
  else {
    const f=style.tone;
    // An original, restrained synth bed; users can supply a track for a specific sound.
    const expr=`0.16*sin(2*PI*${f}*t)+0.08*sin(2*PI*${f*1.5}*t)+0.06*sin(2*PI*${f*2}*t)+0.08*sin(2*PI*${f/2}*t)*exp(-4*mod(t\\,${style.pace}))`;
    args.push('-f','lavfi','-i',`aevalsrc=${expr}:s=44100`);
  }
  args.push('-map','0:v:0','-map','1:a:0','-t',d,'-c:v','copy','-af',`volume=${music ? '0.8' : '0.65'},afade=t=in:st=0:d=0.4,afade=t=out:st=${fadeOut}:d=1`,'-c:a','aac','-b:a','160k','-movflags','+faststart','-shortest',output);
  progress(90, 'Mixing soundtrack', plan); await run('ffmpeg',args); progress(100,'Ready',plan); return plan;
}
module.exports={STYLES,chooseStyle,makePlan,probe,render};
