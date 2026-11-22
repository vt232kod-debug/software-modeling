# Лаб. 9: підрахунок метрик за текстом .puml попередніх лабораторних. Запуск: python3 -I Лаб9_метрики.py
import re, sys, json
import os
R=os.path.join(os.path.dirname(os.path.abspath(__file__)),"..")+"/"
src=open(R+"lab02_classes/classes.puml",encoding="utf-8").read().split("\n")
classes={}; cur=None; kind={}
rels=[]
for ln in src:
    s=ln.strip()
    if s.startswith("'"): continue
    m=re.match(r'^  (abstract class|class|interface)\s+(\S+)\s*\{',ln)
    if m: cur=m.group(2); classes[cur]=[]; kind[cur]=m.group(1); continue
    if cur and ln=="  }": cur=None; continue
    if cur:
        if s.startswith("..") or "{field}" in s: continue
        m=re.match(r'^[+\-#~]\s*(?:\{\w+\}\s*)?([^\s:(]+)\((.*)',s)
        if m: classes[cur].append((m.group(1),m.group(2)))
        continue
    m=re.match(r'^(\S+)\s+(?:"[^"]*"\s+)?(<\|--|<\|\.\.|\*--|o--|--|\.\.>|-->)\s+(?:"[^"]*"\s+)?(\S+)',ln)
    if m and m.group(1) in classes or (m and m.group(3) in classes):
        rels.append((m.group(1),m.group(2),m.group(3)))
names=list(classes)
dit={c:0 for c in names}; noc={c:0 for c in names}; cbo={c:set() for c in names}
for a,t,b in rels:
    if t=="<|--": dit[b]+=1; noc[a]+=1
    elif t=="<|..": noc[a]+=1
    else:
        cbo[a].add(b); cbo[b].add(a)
for c,ms in classes.items():
    for n,rest in ms:
        for o in names:
            if o!=c and re.search(r'(?<!\w)'+re.escape(o)+r'(?!\w)',rest): cbo[c].add(o); cbo[o].add(c)
rows=[]
for c in names:
    w=len(classes[c]); ext=sum('<<розширення>>' in r for n,r in classes[c])
    rows.append((c,kind[c],w,ext,dit[c],noc[c],len(cbo[c])))
out=["| Клас | WMC | DIT | NOC | CBO |","|---|---|---|---|---|"]
for c,k,w,e,d,n,b in rows:
    tag=" (інтерфейс)" if k=="interface" else (" (абстрактний)" if k.startswith("abs") else "")
    out.append(f"| `{c}`{tag} | {w}{' (з них '+str(e)+' розширення)' if e else ''} | {d} | {n} | {b} |")
print("\n".join(out))
print(len(names),"classes;",len(rels),"rels"); 
for r in rows: print(r)
print("sumWMC",sum(r[2] for r in rows),"maxCBO",max(rows,key=lambda r:r[6])[::6])
# V(G) state
E=[("S","Нова"),("Нова","Чекає"),("Нова","Повт"),("Чекає","Настав"),("Настав","Чекає"),("Чекає","Чекає"),("Чекає","Повт"),("Настав","Повт"),("Повт","Повт"),("Повт","Перев"),("Перев","Перев"),("Перев","Повт")]
leaves=["Нова","Чекає","Настав","Повт","Перев"]
E+= [(l,"F") for l in leaves]
N=set(x for e in E for x in e)
def d1(E):
    from collections import Counter
    o=Counter(a for a,b in E); return sum(k-1 for k in o.values())+1
print("state E,N,V,d+1",len(E),len(N),len(E)-len(N)+2,d1(E))
E2=E+[("Чекає","Відкл"),("Настав","Відкл"),("Відкл","Чекає"),("Відкл","Настав"),("Відкл","F")]
N2=set(x for e in E2 for x in e); print("ext",len(E2),len(N2),len(E2)-len(N2)+2,d1(E2))
# activity
a=open(R+"lab04_activity/activity.puml",encoding="utf-8").read()
A=len(re.findall(r'^\s*:',a,re.M)); A2=len(re.findall(r';(?:<<\w+>>)?\s*$',a,re.M))
print("actions",A,A2,"if",len(re.findall(r'^\s*if \(',a,re.M)),"case",len(re.findall(r'^\s*case \(',a,re.M)),"switch",len(re.findall(r'^\s*switch \(',a,re.M)),"while",len(re.findall(r'^\s*(?:repeat )?while \(|^endwhile|repeat while',a,re.M)),"stop",len(re.findall(r'^\s*stop\s*$',a,re.M)),"fork",len(re.findall(r'^\s*fork\s*$',a,re.M)),"forkagain",len(re.findall(r'fork again',a)))
# stability
M=["Web","API","Plans","Learn","Content","Ext"]
D=[("Web","API"),("API","Plans"),("API","Learn"),("API","Content"),("API","Ext"),("Plans","Ext"),("Learn","Ext"),("Content","Ext")]
for m in M:
    ca=sum(b==m for a_,b in D); ce=sum(a_==m for a_,b in D); print(m,ca,ce,round(ce/(ca+ce),2))
