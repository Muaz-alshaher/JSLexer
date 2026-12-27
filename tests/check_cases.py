import subprocess, sys, re, os, tempfile
# Usage (from the project folder, after "mvn compile"):
#     python tests/check_cases.py < tests/parser_cases.txt
#     python tests/check_cases.py < tests/requirements_cases.txt
# Cases are separated by a line that contains only @@ .
# Another classpath can be given with the JS_CP environment variable.
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RUNTIME = os.path.expanduser("~/.m2/repository/org/antlr/antlr4-runtime/4.13.2/antlr4-runtime-4.13.2.jar")
CP = os.environ.get("JS_CP", os.pathsep.join([os.path.join(ROOT, "target", "classes"), RUNTIME]))
TMP = os.path.join(tempfile.gettempdir(), "js_case_in.js")
def run(code):
    with open(TMP, 'w', encoding='utf-8') as f: f.write(code)
    r = subprocess.run(["java", "-cp", CP, "ParserMain", TMP, "--lisp"], capture_output=True, text=True, encoding='utf-8')
    return r.returncode, r.stdout
def parse(s):
    toks=re.findall(r'\[[^\s]*\]|\(|\)|[^\s()\[]+',s); i=0
    def node():
        nonlocal i
        if toks[i]=='(':
            i+=1; ch=[]
            while toks[i]!=')': ch.append(node())
            i+=1; return ch
        t=toks[i]; i+=1; return t[1:-1] if t.startswith('[') else t
    return node()
def show(n):
    if isinstance(n,str): return n
    h,*c=n
    if h=='expression' or h=='primary' or h=='literal' or h=='expressionSequence' or h=='propertyName':
        if len(c)==1: return show(c[0])
        return "("+" ".join(show(x) for x in c)+")"
    if h in('program','statement','eos'):
        return " ".join(x for x in (show(y) for y in c) if x and x not in(';','<EOF>'))
    return h+"["+" ".join(show(x) for x in c)+"]"
cases=sys.stdin.read().split('\n@@\n')
for c in cases:
    c=c.strip('\n')
    rc,out=run(c)
    first=out.split('\n')[0]
    print(repr(c)[:70].ljust(72), '=>', show(parse(first)) if rc==0 else 'ERROR: '+out.split('\n')[0][:150])
