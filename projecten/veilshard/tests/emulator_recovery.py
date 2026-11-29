"""Temporarily corrupt both copies of this app's emulator-only test save, then restore them."""
import argparse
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


if not args.use_existing_test_data or not args.serial.startswith("emulator-") or adb("shell", "getprop", "ro.kernel.qemu") != "1":
    raise SystemExit("Requires --use-existing-test-data and an Android emulator.")
primary, backup = "files/veilshard-save.json", "files/veilshard-save-backup.json"
original_primary = adb("shell", "run-as", PACKAGE, "cat", primary)
original_backup = adb("shell", "run-as", PACKAGE, "cat", backup)
adb("shell", "am", "force-stop", PACKAGE)
adb("shell", "run-as", PACKAGE, "cp", primary, "files/validation-primary.json")
adb("shell", "run-as", PACKAGE, "cp", backup, "files/validation-backup.json")
try:
    adb("shell", "run-as", PACKAGE, "dd", "if=/dev/zero", "of=" + primary, "bs=1024", "count=1025")
    adb("shell", "am", "start", "-W", "-n", PACKAGE + "/.MainActivity")
    time.sleep(1)
    adb("shell", "uiautomator", "dump", "/sdcard/veilshard-recovery.xml")
    ui = adb("shell", "cat", "/sdcard/veilshard-recovery.xml")
    assert "previous local save was recovered" in ui, "An oversized primary did not recover the backup."
    width, height = map(int, adb("shell", "wm", "size").split(":")[-1].strip().split("x"))
    scale = min(width / 390, height / 844)
    left, top = (width - 390 * scale) / 2, (height - 844 * scale) / 2
    def tap(x, y):
        adb("shell", "input", "tap", round(left + x * scale), round(top + y * scale))
    tap(195, 720)
    time.sleep(.3)
    backup_scene = json.loads(original_backup)["scene"]
    action = {"INTRO": (195,760), "CAMP": (195,522), "FIGHT": (108,672), "VICTORY": (195,760),
              "DEFEAT": (195,758), "RELIC": (195,241), "ENDING": (195,760)}[backup_scene]
    tap(*action)
    time.sleep(.4)
    repaired = json.loads(adb("shell", "run-as", PACKAGE, "cat", primary))
    assert repaired["scene"] != backup_scene or backup_scene == "FIGHT", "The recovered game did not save the next action."
    assert adb("shell", "run-as", PACKAGE, "cat", backup) == original_backup, "The good backup was overwritten during repair."
    print("PASS: an oversized damaged primary recovered and allowed the next action to save.")
    adb("shell", "am", "force-stop", PACKAGE)
    adb("shell", "run-as", PACKAGE, "cp", "/dev/null", primary)
    adb("shell", "am", "start", "-W", "-n", PACKAGE + "/.MainActivity")
    time.sleep(1)
    adb("shell", "uiautomator", "dump", "/sdcard/veilshard-recovery.xml")
    ui = adb("shell", "cat", "/sdcard/veilshard-recovery.xml")
    assert "previous local save was recovered" in ui, "The previous-save recovery warning was not shown."
    assert adb("shell", "run-as", PACKAGE, "cat", backup) == original_backup, "The valid backup was changed."
    adb("shell", "screencap", "-p", "/sdcard/veilshard-recovered.png")
    adb("pull", "/sdcard/veilshard-recovered.png", ROOT / "validation" / "screenshots" / "recovery-final.png")
    print("PASS: a damaged primary recovered the previous copy and displayed a warning.")
    adb("shell", "am", "force-stop", PACKAGE)
    adb("shell", "run-as", PACKAGE, "cp", "/dev/null", backup)
    adb("shell", "am", "start", "-W", "-n", PACKAGE + "/.MainActivity")
    time.sleep(1)
    adb("shell", "uiautomator", "dump", "/sdcard/veilshard-recovery.xml")
    ui = adb("shell", "cat", "/sdcard/veilshard-recovery.xml")
    assert "Save could not be read" in ui, "The damaged-save warning was not shown."
    assert not adb("shell", "run-as", PACKAGE, "cat", primary), "The damaged primary was overwritten."
    assert not adb("shell", "run-as", PACKAGE, "cat", backup), "The damaged backup was overwritten."
    target = ROOT / "validation" / "screenshots" / "both-saves-damaged.png"
    adb("shell", "screencap", "-p", "/sdcard/veilshard-damaged.png")
    adb("pull", "/sdcard/veilshard-damaged.png", target)
    print("PASS: both damaged copies triggered a visible warning and were not overwritten.")
finally:
    adb("shell", "am", "force-stop", PACKAGE)
    adb("shell", "run-as", PACKAGE, "cp", "files/validation-primary.json", primary)
    adb("shell", "run-as", PACKAGE, "cp", "files/validation-backup.json", backup)
    assert adb("shell", "run-as", PACKAGE, "cat", primary) == original_primary
    assert adb("shell", "run-as", PACKAGE, "cat", backup) == original_backup
    print("Restored both emulator test-save copies.")
