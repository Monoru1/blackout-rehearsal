"""Materialize the pinned PICO sample bootstrap and apply the Blackout overlay."""
import argparse
from pathlib import Path
import shutil
import subprocess
import xml.etree.ElementTree as ET

PIN = "38b48fce94d0a8ddcedf1a98ee8aa4ef27fb4742"
NS = "http://schemas.android.com/apk/res/android"
A = "{"+NS+"}"
HOME = Path(__file__).resolve().parents[1]
p = argparse.ArgumentParser()
p.add_argument("reference", type=Path)
p.add_argument("output", type=Path)
args = p.parse_args()
source, out = args.reference.resolve(), args.output.resolve()
if subprocess.check_output(["git", "-C", str(source), "rev-parse", "HEAD"], text=True).strip() != PIN:
    p.error("reference must be the documented 6.3.4 sample commit")
if out.exists() or source == out or source in out.parents:
    p.error("choose a new output directory outside the reference")
if subprocess.check_output(["git", "-C", str(source), "status", "--porcelain"], text=True).strip():
    p.error("reference checkout must be clean")
shutil.copytree(source, out, ignore=shutil.ignore_patterns(".git", ".github", ".gradle", "local.properties", "build"))
app = out / "app"
main = app / "src/main"
shutil.copyfile(HOME / "native/Main.kt", main / "java/com/pico/spatialui/sample/Main.kt")
engine = main / "java/com/ryadsaka/blackout/engine"
engine.mkdir(parents=True)
shutil.copyfile(HOME / "engine/Recovery.kt", engine/"Recovery.kt")
tests = app / "src/test/java/com/ryadsaka/blackout/engine"
tests.mkdir(parents=True)
shutil.copyfile(HOME / "engine/RecoveryTest.kt", tests/"RecoveryTest.kt")
gradle = app / "build.gradle.kts"
text = gradle.read_text(encoding="utf-8")
old = 'applicationId = "com.pico.spatialui.sample"'
assert text.count(old) == 1
gradle.write_text(text.replace(old, 'applicationId = "com.ryadsaka.blackout"'), encoding="utf-8")
ET.register_namespace("android", NS)
ET.register_namespace("tools", "http://schemas.android.com/tools")
manifest = main/"AndroidManifest.xml"
tree = ET.parse(manifest)
application = tree.getroot().find("application")
assert application is not None
application.set(A+"label", "Blackout Rehearsal")
activity = application.find("activity")
assert activity is not None
for node in list(activity):
    if node.tag == "meta-data" and node.get(A+"name","").startswith("pico.spatial.windowcontainer."):
        activity.remove(node)
for key, value in {"id": "MainStage", "style": "1"}.items():
    ET.SubElement(activity, "meta-data", {A+"name":"pico.spatial.stage."+key,A+"value":value})
tree.write(manifest, encoding="utf-8", xml_declaration=True)
print("Prepared", out, "from", PIN)
