"""Static coverage proof + cross-check JUnit evidence; no business code edits."""
from pathlib import Path
from fractions import Fraction
from collections import Counter
import json, re, xml.etree.ElementTree as ET
r=Path(__file__).resolve().parent
d=json.loads((r/'design.json').read_text(encoding='utf8'))
truth={}; evaluated={}
for row in d['program1']:
    x,y,z=row['input']; a,b,c,e=x>=3,y==0,z<=5,x<z
    truth[row['id']]={'A':a,'B':b,'C':c,'D':e,'D1':a and b,'D2':c or e}
    evaluated[row['id']]={'A':a,'B':b if a else 'SKIP','C':c,'D':e if not c else 'SKIP'}
    oracle=(z+x if a and b else 0)+(x if c or e else y)
    assert oracle==row['expected']
proof={}
for condition,(i,j) in d['pairs'].items():
    group,decision=('AB','D1') if condition in 'AB' else ('CD','D2')
    other=next(k for k in group if k!=condition)
    assert truth[i][condition]!=truth[j][condition]
    assert truth[i][other]==truth[j][other]
    assert truth[i][decision]!=truth[j][decision]
    assert evaluated[i][condition]!='SKIP' and evaluated[j][condition]!='SKIP'
    proof[condition]={'pair':[i,j],'other_condition':other,'other_value':truth[i][other],'decision':decision,'outcomes':[truth[i][decision],truth[j][decision]]}
edges=[tuple(e) for e in d['edges']]
vectors=[]
for row in d['program2']:
    n,k,f=row['input']
    oracle=10 if k<=0 else n-10 if f else 10*(2**k) if n%3==0 else 10+5*k
    assert oracle==row['expected']
    # Predict control-flow from immutable flag/num and finite k, not instrumentation.
    path=[1,2]
    for _ in range(max(0,k)):
        path.append(3)
        if f:
            path.extend([4,5,10]); break
        path.extend([6,7 if n%3==0 else 8,9,2])
    else:
        path.append(10)
    assert path==row['path']
    counts=Counter(zip(path,path[1:])); assert set(counts)<=set(edges)
    if row['id'] in ['P1','P2','P3','P4']:
        vectors.append([counts[e] for e in edges])
# Rational row reduction checks independence of the 4 edge-count vectors.
m=[[Fraction(v) for v in row] for row in vectors]; rank=0
for col in range(len(edges)):
    pivot=next((i for i in range(rank,len(m)) if m[i][col]),None)
    if pivot is None: continue
    m[rank],m[pivot]=m[pivot],m[rank]
    scale=m[rank][col]; m[rank]=[v/scale for v in m[rank]]
    for i in range(len(m)):
        if i!=rank:
            scale=m[i][col]; m[i]=[a-scale*b for a,b in zip(m[i],m[rank])]
    rank+=1
    if rank==len(m): break
assert rank==len(edges)-10+2==4
runs=[]
for folder in sorted((r/'evidence').glob('*/run.json')):
    meta=json.loads(folder.read_text(encoding='utf8')); tests=[]; output=''
    for p in sorted(folder.parent.glob('TEST-*.xml')):
        root=ET.parse(p).getroot()
        assert root.get('name') in ['com.example.lab3.Program1Test','com.example.lab3.Program2Test']
        for t in root.findall('testcase'):
            assert t.find('failure') is None and t.find('error') is None and t.find('skipped') is None
            tests.append(t.get('name')); output+=''.join(t.findtext('system-out') or '')
    assert len(tests)==len(set(tests))==11
    actual={i:int(v) for i,v in re.findall(r'([MP]\d+) input=.*? actual=(-?\d+)',output)}
    assert len(actual)==11
    for row in d['program1']+d['program2']:
        assert actual[row['id']]==row['expected']
    integrity=json.loads((folder.parent/'source-integrity.json').read_text(encoding='utf8'))
    assert all(item['unchanged'] for item in integrity)
    runs.append({'run_id':meta['run_id'],'maven_exit_code':meta['exit_code'],'discovered':len(tests),'executed':11,'passed':11,'failures':0,'errors':0,'skipped':0,'actual':actual})
assert runs
result={'method':'Static proof linked to actual JUnit inputs/results; not instrumented condition/path coverage','truth':truth,'evaluated':evaluated,'mcdc_pairs':proof,'mcdc_obligations_satisfied':4,'mcdc_obligations_total':4,'cfg_nodes':10,'cfg_edges':12,'cyclomatic_complexity':4,'edge_order':edges,'basis_edge_count_vectors':vectors,'basis_rank':rank,'runs':runs}
(r/'evidence/design-audit.json').write_text(json.dumps(result,ensure_ascii=False,indent=2),encoding='utf8')
print(json.dumps(result,ensure_ascii=False,indent=2))
