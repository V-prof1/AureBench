const {chromium}=require('playwright-core');
const http=require('node:http'),fs=require('node:fs'),path=require('node:path'),assert=require('node:assert/strict');
(async()=>{
const server=http.createServer((req,res)=>{let p=path.basename(new URL(req.url,'http://localhost').pathname)||'index.html';if(!['index.html','manifest.webmanifest','icon.svg','sw.js'].includes(p)){res.writeHead(404);return res.end()}res.setHeader('Content-Type',p.endsWith('.html')?'text/html':p.endsWith('.js')?'text/javascript':p.endsWith('.svg')?'image/svg+xml':'application/json');res.end(fs.readFileSync(p))});
await new Promise(r=>server.listen(0,'127.0.0.1',r));let browser;
try{
browser=await chromium.launch({executablePath:process.env.CHROME_BIN||'/usr/bin/google-chrome',headless:true,args:['--no-sandbox','--enable-unsafe-swiftshader','--use-angle=swiftshader']});
const page=await browser.newPage({viewport:{width:393,height:873},deviceScaleFactor:2,hasTouch:true,isMobile:true});let errors=[];page.on('pageerror',e=>errors.push(e.message));page.on('console',m=>{if(m.type()==='error'&&m.text().includes('AureBench render'))errors.push(m.text())});
await page.goto('http://127.0.0.1:'+server.address().port+'/index.html');await page.waitForFunction(()=>typeof projectReady10!=='undefined'&&projectReady10,{timeout:15000});await page.waitForFunction(()=>typeof model!=='undefined'&&model.cubes.length===1);
assert.equal(await page.locator('.ver').textContent(),' 11.2');
await page.evaluate(()=>{document.querySelector('[data-tab="model"]').click();setPanel(true);setSub('properties')});
await page.locator('#panelFloat11').click();assert.equal(await page.locator('#panel').evaluate(e=>e.classList.contains('float11')),true);
await page.locator('#panelMin11').click();assert.equal(await page.locator('#panel').evaluate(e=>e.classList.contains('collapsed')),true);
await page.locator('#panelMin11').click();await page.locator('#panelFloat11').click();assert.equal(await page.locator('#panel').evaluate(e=>e.classList.contains('float11')),false);
await page.evaluate(()=>{newShape('cube');if(model.cubes.length!==2)throw Error('add object failed');undo();if(model.cubes.length!==1)throw Error('undo failed');redo();if(model.cubes.length!==2)throw Error('redo failed');setSub('properties')});
await page.evaluate(()=>{setTool('face');setPrecision12(3);setFaceSide12(2);let c=current(),before=c.p.slice(),size=c.s[0];nudgeFace12(1);if(Math.abs(c.s[0]-size-.015625)>1e-8||Math.abs(c.p[0]-before[0]-.0078125)>1e-8)throw Error('Independent face adjustment');setTool('move');let p=c.p[0];document.querySelector('[data-nudge12="0,1"]').click();if(Math.abs(c.p[0]-p-.015625)>1e-8)throw Error('Micro nudge');setTool('orbit')});
await page.evaluate(()=>{setPanel(false);fit([current()]);document.querySelector('[data-view="front"]').click();setTool('face');setPrecision12(3);draw()});
assert.equal(await page.locator('#precisionDock12').isHidden(),true);
assert.equal(await page.locator('#quickPrecision13').inputValue(),'3');
let grip=await page.evaluate(()=>{let h=handles.find(h=>h.faceSide===0),b=canvas.getBoundingClientRect();if(!h)throw Error('Visible face handle missing');return{x:b.left+h.a.x,y:b.top+h.a.y,size:current().s[2],id:current().id}});
await page.mouse.move(grip.x,grip.y);await page.mouse.down();await page.mouse.move(grip.x,grip.y-35,{steps:6});await page.mouse.up();
assert.ok(await page.evaluate(({size,id})=>current()?.id===id&&current().s[2]>size,grip),'Head-on face drag');
await page.evaluate(()=>{setTool('move');if(!document.getElementById('precisionDock12').hidden)throw Error('Unexpected large panel');togglePrecision13(true);if(document.getElementById('precisionDock12').hidden)throw Error('Optional precise panel unavailable');togglePrecision13(false);setTool('orbit');setPanel(true);setSub('properties')});
await page.locator('#convertMesh11').click();await page.waitForFunction(()=>current()?.shape==='mesh');
assert.equal(await page.evaluate(()=>current().mesh.v.length),108);
await page.evaluate(()=>{document.querySelector('[data-tab="paint"]').click();document.querySelector('[data-tab="rig"]').click();document.querySelector('[data-tab="anim"]').click();document.querySelector('[data-tab="render"]').click();document.querySelector('[data-tab="model"]').click()});
await page.evaluate(()=>{resetLayout11();setPanel(false)});
await page.waitForTimeout(300);
assert.deepEqual(errors,[]);
await page.evaluate(()=>saveLocal10());await page.reload();await page.waitForFunction(()=>projectReady10&&model.cubes.length===2);
assert.deepEqual(errors,[]);
console.log('PASS: mobile initialization, floating/minimizing/docking, geometry, undo/redo, mesh conversion, workspace tabs and project persistence');
}finally{if(browser)await browser.close();server.close()}
})().catch(e=>{console.error(e);process.exitCode=1});