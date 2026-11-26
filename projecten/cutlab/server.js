const express = require('express');
const multer = require('multer');
const fs = require('node:fs/promises');
const path = require('node:path');
const crypto = require('node:crypto');
const { STYLES, render } = require('./engine');

const app = express();
const data = path.join(__dirname, 'data');
const uploads = path.join(data, 'uploads');
const outputs = path.join(data, 'outputs');
const jobs = new Map();
const upload = multer({ dest: uploads, limits: { fileSize: 500 * 1024 * 1024, files: 11, fieldSize: 4096 } });
app.use(express.static(path.join(__dirname, 'public')));
app.use('/outputs', express.static(outputs, { dotfiles: 'deny', index: false }));
app.get('/api/styles', (_req,res) => res.json(Object.entries(STYLES).map(([id, s]) => ({ id, name:s.name }))));
app.get('/api/jobs/:id', (req,res) => { const job=jobs.get(req.params.id); if (!job) return res.status(404).json({error:'Job not found'}); res.json(job); });
app.post('/api/render', upload.fields([{name:'clips',maxCount:10},{name:'music',maxCount:1}]), async (req,res) => {
  const all = [...(req.files?.clips || []), ...(req.files?.music || [])];
  if (!req.files?.clips?.length) { await Promise.all(all.map(f=>fs.rm(f.path,{force:true}))); return res.status(400).json({error:'Add at least one video clip.'}); }
  const id=crypto.randomUUID(); const dir=path.join(data,id); await fs.mkdir(dir,{recursive:true});
  const job={id,status:'queued',progress:0,message:'Preparing your footage'}; jobs.set(id,job); res.status(202).json(job);
  (async () => {
    try {
      job.status='rendering';
      const plan=await render(req.files.clips.map(f=>f.path), req.files.music?.[0]?.path, String(req.body.prompt || '').slice(0,500), req.body.style, dir, path.join(outputs,`${id}.mp4`), (progress,message,plan) => Object.assign(job,{progress,message,plan}));
      Object.assign(job,{status:'done',progress:100,message:'Your edit is ready',plan,output:`/outputs/${id}.mp4`});
    } catch(e) { Object.assign(job,{status:'error',error:e.message,message:'Could not render your edit'}); }
    finally { await Promise.all(all.map(f=>fs.rm(f.path,{force:true}))); await fs.rm(dir,{recursive:true,force:true}); }
  })();
});
app.use((err,_req,res,_next) => { console.error(err); res.status(400).json({error:err.message || 'Upload failed'}); });
async function start() { await fs.mkdir(uploads,{recursive:true}); await fs.mkdir(outputs,{recursive:true}); const port=Number(process.env.PORT || 4177); app.listen(port,'127.0.0.1',()=>console.log(`Cutlab running at http://127.0.0.1:${port}`)); }
if (require.main === module) start().catch(console.error);
module.exports={app,start};
