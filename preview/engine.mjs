export const stations = Object.freeze([
  Object.freeze({id:'vault', name:'Backup Vault', zone:'LEFT PORTAL', duration:3, needs:[], proof:'Snapshot verified'}),
  Object.freeze({id:'identity', name:'Identity Core', zone:'FAR FIELD', duration:2, needs:['vault'], proof:'Test sign-in passed'}),
  Object.freeze({id:'dispatch', name:'Dispatch', zone:'RIGHT PORTAL', duration:3, needs:['identity'], proof:'Test message delivered'})
]);
export const objective = 10;
const byId = Object.fromEntries(stations.map(s => [s.id,s]));
export const reset = () => ({ minute:0, state:Object.fromEntries(stations.map(s=>[s.id,'offline'])), log:[] });
export function act(prev,id){
  const s = Object.hasOwn(byId,id) ? byId[id] : null;
  if (!s || prev.state[id]==='verified' || prev.state.dispatch==='verified') return prev;
  const missing = s.needs.find(n=>prev.state[n]!=='verified');
  const minute = prev.minute + (missing ? 3 : s.duration);
  const event = missing
    ? { minute,id,kind:'blocked',detail:`Waiting for ${byId[missing].name}. Retry cost: 3 minutes.` }
    : { minute,id,kind:'verified',detail:s.proof };
  return {minute,state:{...prev.state,[id]:missing?'blocked':'verified'},log:[...prev.log,event]};
}
export const verdict = s => s.state.dispatch!=='verified' ? 'RECOVERY IN PROGRESS' : s.minute<=objective ? 'OBJECTIVE MET' : 'OBJECTIVE MISSED';
