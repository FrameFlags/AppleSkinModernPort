#!/usr/bin/env python3
"""Upload Apple Skin modern port jars to CurseForge."""
import json, os, glob, subprocess, pathlib

PROJECT_ID = os.environ["PROJECT_ID"]
TOKEN = os.environ["TOKEN"]
JAR_DIR = "/tmp/cf-jars"

# game version ids
MC = {
 "1.20.1":9990, "1.21.1":11779, "1.21.4":12281,
 "1.21.8":13620, "1.21.11":14406, "26.3":17045,
}
LOADER = {"fabric":7499, "forge":7498, "neoforge":10150}
JAVA = {"1.20.1":8326, "1.21.1":11135, "1.21.4":11135, "1.21.8":11135,
        "1.21.11":11135, "26.3":14454}
ENV = 9638

def parse_variant(name):
    # appleskinmodernport-<mc>-<loader>-1.0.0.jar
    base = name.replace("appleskinmodernport-","").replace("-1.0.0.jar","")
    # mc may be 1.20.1 / 1.21.11 / 26.3
    parts = base.split("-")
    # last part is loader
    loader = parts[-1]
    mc = "-".join(parts[:-1])
    # normalize mc: 1.20.1, 1.21.1, etc. (already)
    return mc, loader

jars = sorted(glob.glob(f"{JAR_DIR}/**/*.jar", recursive=True))
print(f"Found {len(jars)} jars")
for j in jars:
    name = pathlib.Path(j).name
    mc, loader = parse_variant(name)
    if mc not in MC:
        print(f"SKIP unknown mc {mc}: {name}")
        continue
    gv = [MC[mc], LOADER[loader], JAVA[mc], ENV]
    names = ["Client", {"fabric":"Fabric","forge":"Forge","neoforge":"NeoForge"}[loader]]
    meta = {
      "changelogType":"markdown",
      "changelog":"GitHub-only build, CI green, in-game probe PASS.",
      "displayName": f"Apple Skin modern port of squeek502 1.0.0 ({loader.title()} {mc})",
      "gameVersions": gv,
      "gameVersionNames": names,
      "releaseType":"release",
      "isMarkedForManualRelease": False,
    }
    cmd = ["curl","-s","-o","/tmp/cf_resp.txt","-w","%{http_code}",
           "-X","POST", f"https://minecraft.curseforge.com/api/projects/{PROJECT_ID}/upload-file",
           "-H", f"X-Api-Token: {TOKEN}",
           "-F", f"metadata={json.dumps(meta)}",
           "-F", f"file=@{j}"]
    print(f"Uploading {name} ...", end=" ", flush=True)
    r = subprocess.run(cmd, capture_output=True, text=True)
    code = r.stdout.strip()
    body = pathlib.Path("/tmp/cf_resp.txt").read_text() if pathlib.Path("/tmp/cf_resp.txt").exists() else ""
    print(code, body[:120])
EOF
chmod +x upload_cf.py
cp upload_cf.py /tmp/ 2>/dev/null
ls -la upload_cf.py