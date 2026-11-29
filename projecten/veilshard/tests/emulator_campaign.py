"""Exercise the real Android UI offline on an emulator. Requires explicit test-data reset."""
import argparse
import json
import os
import subprocess
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
PACKAGE = "com.veilshard.game"
parser = argparse.ArgumentParser()
parser.add_argument("--adb", default=os.environ.get("ADB", "adb"))
parser.add_argument("--serial", default="emulator-5554")
parser.add_argument("--reset-test-data", action="store_true", help="Erase this app's data on the emulator before testing")
args = parser.parse_args()


def adb(*command, check=True):
    result = subprocess.run([args.adb, "-s", args.serial, *map(str, command)], text=True, capture_output=True)
    if check and result.returncode:
        raise RuntimeError(f"adb {command}: {result.stderr or result.stdout}")
    return result.stdout.strip()


def save():
    return json.loads(adb("shell", "run-as", PACKAGE, "cat", "files/veilshard-save.json"))


def tap(x, y):
    adb("shell", "input", "tap", round(left + x * scale), round(top + y * scale))


def wait_change(before, x, y):
    old = json.dumps(before, sort_keys=True)
    for attempt in range(2):
        tap(x, y)
        for _ in range(35):
            time.sleep(.10)
            try:
                now = save()
                if json.dumps(now, sort_keys=True) != old:
                    return now
            except (ValueError, RuntimeError):
                pass
    raise AssertionError(f"No saved state change after tap {x},{y}; state={before}")


def screenshot(name):
    target = ROOT / "validation" / "screenshots" / name
    target.parent.mkdir(parents=True, exist_ok=True)
    adb("shell", "screencap", "-p", "/sdcard/veilshard-test.png")
    adb("pull", "/sdcard/veilshard-test.png", target)


if not args.reset_test_data:
    raise SystemExit("Refusing to erase app data without --reset-test-data.")
if not args.serial.startswith("emulator-") or adb("shell", "getprop", "ro.kernel.qemu") != "1":
    raise SystemExit("This test only resets its package on an Android emulator.")

dimensions = adb("shell", "wm", "size").split(":")[-1].strip().split("x")
width, height = map(int, dimensions)
scale = min(width / 390, height / 844)
left, top = (width - 390 * scale) / 2, (height - 844 * scale) / 2
adb("shell", "svc", "wifi", "disable")
adb("shell", "svc", "data", "disable")
adb("shell", "pm", "clear", PACKAGE)
adb("logcat", "-c")
adb("shell", "am", "start", "-W", "-n", PACKAGE + "/.MainActivity")
time.sleep(1)
screenshot("campaign-intro.png")
tap(195, 760)
for _ in range(30):
    time.sleep(.1)
    try:
        state = save()
        break
    except (ValueError, RuntimeError):
        pass
else:
    raise AssertionError("Beginning the game did not write the first save.")
assert state["scene"] == "CAMP", state

turns = 0
last_stage = -1
resumed = False
while state["stage"] < 24 or state["scene"] in ("VICTORY", "RELIC"):
    scene, stage = state["scene"], state["stage"]
    if stage != last_stage:
        print(f"Hunt {stage + 1}, scene {scene}, level {state['level']}, defeats {state['defeats']}", flush=True)
        last_stage = stage
    if scene == "CAMP":
        if state["talentPoints"]:
            tap(108, 596)
            time.sleep(.2)
            while state["talentPoints"]:
                for i, limit in ((0,2),(1,2),(3,2),(4,1),(2,2),(5,2),(0,5),(1,5),(3,5),(2,5),(5,3)):
                    if state["talents"][i] < limit:
                        state = wait_change(state, 200, 148 + i * 88 + 35)
                        break
                else:
                    raise AssertionError("No talent can be purchased")
            tap(195, 755)
            time.sleep(.2)
        max_hp = 76 + (state["level"] - 1) * 7 + state["talents"][1] * 14 + state["relics"][1] * 16
        while state["health"] < max_hp * .70 and state["shards"] >= 14:
            state = wait_change(state, 108, 666)
        while state["potions"] < 3 and state["shards"] >= 12:
            state = wait_change(state, 282, 666)
        state = wait_change(state, 195, 522)
        if stage in (0, 6, 12, 18):
            screenshot(f"campaign-zone-{stage // 6 + 1}.png")
    elif scene == "FIGHT":
        if not resumed and state["enemyTurn"] >= 1:
            before = state.copy()
            adb("shell", "am", "force-stop", PACKAGE)
            adb("shell", "am", "start", "-W", "-n", PACKAGE + "/.MainActivity")
            time.sleep(.6)
            state = save()
            assert state == before, "An interruption changed the saved battle."
            resumed = True
            print("Mid-fight force-stop and resume preserved the entire save.", flush=True)
        cycle, kind = state["enemyTurn"] % 3, state["enemyKind"]
        zone = stage // 6
        heavy = (kind == 1 and cycle == 1) or (kind == 3 and ((zone == 0 and cycle == 1) or (zone in (1, 3) and cycle == 2)))
        attack = 6 + stage + (2 if kind == 3 else 0)
        max_hp = 76 + (state["level"] - 1) * 7 + state["talents"][1] * 14 + state["relics"][1] * 16
        strike = 9 + (state["level"] - 1) * 2 + state["talents"][0] * 2
        if heavy and state["shield"] < attack:
            xy = (108, 672)
        elif state["health"] <= max_hp * .48 and state["potions"]:
            xy = (195, 742)
        elif state["focus"] >= 3 and state["enemyHealth"] + state["enemyWard"] <= strike * 2 + 4:
            xy = (282, 672)
        elif state["focus"] >= 2:
            xy = (282, 597)
        else:
            xy = (108, 597)
        state = wait_change(state, *xy)
        turns += 1
        assert turns < 1500, "Campaign exceeded the turn limit."
    elif scene == "VICTORY":
        state = wait_change(state, 195, 760)
    elif scene == "RELIC":
        state = wait_change(state, 195, 181 + 2 * 154 + 60)
    elif scene == "DEFEAT":
        assert state["defeats"] < 15, "The campaign strategy repeatedly failed."
        state = wait_change(state, 195, 758)
    elif scene == "ENDING":
        break
    else:
        raise AssertionError(f"Unexpected scene {scene}")

assert resumed and state["stage"] == 24 and state["scene"] == "ENDING", state
screenshot("campaign-ending.png")
errors = adb("logcat", "-d", "-s", "AndroidRuntime:E", "VeilshardSave:E", "VeilshardArt:E")
if "FATAL EXCEPTION" in errors or "Could not save" in errors or "Could not load game artwork" in errors:
    raise AssertionError(errors)
print(f"PASS: offline Android UI completed 24 hunts in {turns} moves, level {state['level']}, defeats {state['defeats']}; no fatal/save/art errors.", flush=True)
