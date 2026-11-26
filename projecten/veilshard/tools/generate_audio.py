"""Generate the game's original, small synthesized sound effects without dependencies."""
import math
import random
import struct
import wave
from pathlib import Path

RATE = 22050
OUT = Path(__file__).resolve().parents[1] / "app/src/main/res/raw"
OUT.mkdir(parents=True, exist_ok=True)


def write(name, duration, sample):
    random.seed(404)
    frames = bytearray()
    for i in range(int(RATE * duration)):
        t = i / RATE
        envelope = min(1, t * 60) * max(0, 1 - t / duration) ** 1.7
        value = max(-1, min(1, sample(t) * envelope))
        frames.extend(struct.pack("<h", round(value * 17000)))
    with wave.open(str(OUT / (name + ".wav")), "wb") as sound:
        sound.setparams((1, 2, RATE, 0, "NONE", "not compressed"))
        sound.writeframes(frames)


write("hit", .20, lambda t: .55 * math.sin(2 * math.pi * (250 * t - 420 * t * t)) + .25 * (random.random() * 2 - 1))
write("guard", .25, lambda t: .38 * math.sin(2 * math.pi * 180 * t) + .30 * math.sin(2 * math.pi * 367 * t))
write("skill", .30, lambda t: .38 * math.sin(2 * math.pi * (440 * t + 310 * t * t)) + .17 * math.sin(2 * math.pi * 660 * t))
write("heal", .32, lambda t: .34 * math.sin(2 * math.pi * (392 if t < .13 else 523) * t) + .15 * math.sin(2 * math.pi * 784 * t))
write("victory", .60, lambda t: .36 * math.sin(2 * math.pi * (392 if t < .16 else 494 if t < .32 else 587) * t))
