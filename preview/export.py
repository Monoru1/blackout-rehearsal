from pathlib import Path
p=Path(__file__).parent
html=(p/'index.html').read_text()
engine=(p/'engine.mjs').read_text().replace('export ', '')
html=html.replace("import {stations,reset,act,verdict} from './engine.mjs';", engine)
assert "from './engine.mjs'" not in html
(p.parent/'Blackout-Rehearsal-preview.html').write_text(html,encoding='utf-8')
