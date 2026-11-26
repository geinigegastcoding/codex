"""Capture staged guardian screens on an emulator, restoring its test save afterwards."""
import argparse
import base64
import json
import subprocess
import time
from pathlib import Path

PACKAGE = "com.veilshard.game"
ROOT = Path(__file__).resolve().parents[1]
parser = argparse.ArgumentParser()
parser.add_argument("--adb", default="adb")
parser.add_argument("--serial", default="emulator-5554")
parser.add_argument("--use-existing-test-data", action="store_true")
args = parser.parse_args()


def adb(*command):
    result = subprocess.run([args.adb, "-s", args.serial, *map(str, command)], text=True, capture_output=True)
    if result.returncode:
        raise RuntimeError(result.stderr or result.stdout)
    return result.stdout.strip()


def write_primary(text):
    encoded = base64.b64encode(text.encode()).decode()
    adb("shell", f"run-as {PACKAGE} sh -c 'echo {encoded} | base64 -d > files/veilshard-save.json'")


if not args.use_existing_test_data or not args.serial.startswith("emulator-") or adb("shell", "getprop", "ro.kernel.qemu") != "1":
    raise SystemExit("Requires --use-existing-test-data and an Android emulator.")
original = adb("shell", "run-as", PACKAGE, "cat", "files/veilshard-save.json")
state = json.loads(original)
try:
    for zone in range(4):
        adb("shell", "am", "force-stop", PACKAGE)
        stage = zone * 6 + 5
        maximum = (32 + stage * 4 + zone * 3) * 8 // 5
        state.update(scene="FIGHT", stage=stage, enemyKind=3, enemyHealth=maximum, enemyMax=maximum,
                     enemyWard=0, enemyTurn=0, enemyBleed=0, enemyBleedTurns=0,
                     focus=3, shield=0, poison=0, poisonTurns=0, log="Read the intent. Choose your move.")
        write_primary(json.dumps(state, separators=(",", ":")))
        adb("shell", "am", "start", "-W", "-n", PACKAGE + "/.MainActivity")
        time.sleep(.7)
        adb("shell", "screencap", "-p", "/sdcard/veilshard-guardian.png")
        adb("pull", "/sdcard/veilshard-guardian.png", ROOT / "validation" / "screenshots" / f"guardian-{zone + 1}.png")
        print(f"Captured staged guardian {zone + 1}.", flush=True)
finally:
    adb("shell", "am", "force-stop", PACKAGE)
    write_primary(original)
    assert adb("shell", "run-as", PACKAGE, "cat", "files/veilshard-save.json") == original
    print("Restored the emulator test save.")
