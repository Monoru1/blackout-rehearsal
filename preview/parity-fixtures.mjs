import {stations,reset,act,verdict} from './engine.mjs';
import {writeFileSync} from 'node:fs';
const choices=[...stations.map(s=>s.id),'unknown'];
const sequences=[[]];
for(let step=1;step<=5;step++) sequences.push(...sequences.filter(s=>s.length===step-1).flatMap(s=>choices.map(id=>[...s,id])));
const rows=sequences.map(sequence=>{
 const s=sequence.reduce(act,reset()); const line=sequence.join(',');
 return [line,s.minute,verdict(s),stations.map(x=>s.state[x.id]).join(','),
    s.log.map(x=>[x.minute,x.id,x.kind].join(':')).join(','),s.log.map(x=>x.detail).join('|')].join('\t');
});
writeFileSync('reference/parity-input.txt',sequences.map(x=>x.join(',')).join('\n')+'\n');
writeFileSync('reference/parity-expected.tsv',rows.join('\n')+'\n');
console.log(rows.length+' sequences generated');
