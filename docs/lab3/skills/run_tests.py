"""Run only this group, preserve each attempt, and verify source integrity."""
from pathlib import Path
import subprocess, shutil, json, hashlib, os
from datetime import datetime
r = Path(__file__).resolve().parent
workspace = r.parents[2]
run_id = datetime.now().astimezone().strftime("%Y%m%dT%H%M%S%z")
evidence = r / "evidence" / run_id
evidence.mkdir(parents=True, exist_ok=False)
cmd = [shutil.which("mvn") or "mvn", "-B", "-ntp", "-Dstyle.color=never", "-Dtest=Program1Test,Program2Test", "test"]
started = datetime.now().astimezone().isoformat()
with (evidence / "maven-test.log").open("wb") as log:
    result = subprocess.run(cmd, cwd=r, stdout=log, stderr=subprocess.STDOUT, text=True)
finished = datetime.now().astimezone().isoformat()
meta = {"run_id": run_id, "started": started, "finished": finished, "cwd": str(r), "command": cmd, "exit_code": result.returncode}
(evidence / "run.json").write_text(json.dumps(meta, ensure_ascii=False, indent=2), encoding="utf8")
shutil.copy2(evidence / "maven-test.log", r / "maven-test.log")
for p in (r / "target/surefire-reports").glob("*"):
    if p.is_file():
        shutil.copy2(p, evidence / p.name)
checks=[]
for item in json.loads((r / "evidence/baseline-hashes.json").read_text(encoding="utf8")):
    if item["path"].endswith(".java"):
        src = workspace / item["path"]
        frozen = r / "baseline/src/main/java/com/example/lab3" / src.name
        original_hash = hashlib.sha256(src.read_bytes()).hexdigest()
        copy_hash = hashlib.sha256(frozen.read_bytes()).hexdigest()
        checks.append({"source": str(src), "before": item["sha256"], "after": original_hash, "tested_copy": copy_hash, "unchanged": item["sha256"] == original_hash == copy_hash})
(evidence / "source-integrity.json").write_text(json.dumps(checks, ensure_ascii=False, indent=2), encoding="utf8")
print(json.dumps(meta, ensure_ascii=False, indent=2))
raw_log = (r / "maven-test.log").read_bytes()
try:
    display_log = raw_log.decode("utf8")
except UnicodeDecodeError:
    display_log = raw_log.decode("gb18030")
print(display_log)
if not all(c["unchanged"] for c in checks):
    raise SystemExit("Source integrity check failed")
raise SystemExit(result.returncode)
