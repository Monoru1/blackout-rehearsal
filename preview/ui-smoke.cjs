const assert=require('node:assert/strict');
const fs=require('node:fs');const vm=require('node:vm');const path=require('node:path');
class Element{constructor(){this.children=[];this.dataset={};} append(...c){this.children.push(...c)}replaceChildren(...c){this.children=c}get lastElementChild(){return this.children.at(-1)}focus(){this.focused=true}click(){if(!this.disabled)this.onclick()}}
const nodes=Object.fromEntries(['clock','room','event','log','verdict','reset'].map(k=>[k,new Element()]));
const document={createElement:()=>new Element(),getElementById:id=>nodes[id]??nodes.room.children.find(x=>x.id===id)};
const html=fs.readFileSync(path.join(__dirname,'..','Blackout-Rehearsal-preview.html'),'utf8');
vm.runInNewContext(html.match(/<script type="module">([\s\S]*)<\/script>/)[1],{document});
const click=id=>document.getElementById(id).click();
assert.equal(nodes.room.children.length,3);
['dispatch','vault','identity','dispatch'].forEach(click);
assert.equal(nodes.verdict.textContent,'OBJECTIVE MISSED');assert.equal(nodes.clock.textContent,'11:00');assert.equal(nodes.log.children.length,4);assert.match(nodes.log.children[0].textContent,/Waiting for Identity Core/);
click('reset');assert.equal(nodes.log.children.length,0);assert.equal(nodes.clock.textContent,'00:00');assert.ok(document.getElementById('vault').focused);
['vault','identity','dispatch'].forEach(click);assert.equal(nodes.verdict.textContent,'OBJECTIVE MET');assert.equal(nodes.clock.textContent,'08:00');
console.log('PASS: standalone script, three controls, blocked recovery, both verdicts, reset/focus (DOM shim; not browser/XR).');
