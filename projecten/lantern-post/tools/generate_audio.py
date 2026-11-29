"""Create the game's small, original synthesized sound effects."""
import math
import struct
import wave
from pathlib import Path

RATE = 22050
OUTPUT = Path(__file__).resolve().parents[1] / "app/src/main/res/raw"
OUTPUT.mkdir(parents=True, exist_ok=True)


def render(name, notes, volume=0.28):
    duration = max(start + length for start, length, _ in notes) + 0.1
    frames = []
    for sample in range(int(duration * RATE)):
        time = sample / RATE
        value = 0.0
        for start, length, pitch in notes:
            t = time - start
            if 0 <= t < length:
                envelope = min(1.0, t / 0.008) * (1 - t / length) ** 2
                fundamental = math.sin(2 * math.pi * pitch * t)
                overtone = 0.23 * math.sin(2 * math.pi * pitch * 2.01 * t)
                value += (fundamental + overtone) * envelope
        frames.append(struct.pack("<h", int(max(-1, min(1, value * volume)) * 32767)))
    with wave.open(str(OUTPUT / (name + ".wav")), "wb") as audio:
        audio.setnchannels(1)
        audio.setsampwidth(2)
        audio.setframerate(RATE)
        audio.writeframes(b"".join(frames))


render("step", [(0, 0.07, 330)], 0.16)
render("collect", [(0, 0.16, 659), (0.075, 0.25, 988)])
render("flare", [(0, 0.18, 440), (0.06, 0.2, 660), (0.12, 0.3, 880)], 0.2)
render("hurt", [(0, 0.2, 220), (0.055, 0.25, 165)], 0.23)
render("success", [(0, 0.25, 392), (0.12, 0.26, 494), (0.24, 0.28, 587), (0.38, 0.55, 784)], 0.22)
