package com.veilshard.game;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.SoundPool;

final class GameAudio {
    private final SharedPreferences settings;
    private final SoundPool pool;
    private final int hit, guard, skill, heal, victory;
    private boolean enabled;

    GameAudio(Context context) {
        settings = context.getSharedPreferences("settings", Context.MODE_PRIVATE);
        enabled = settings.getBoolean("sound", true);
        pool = new SoundPool.Builder().setMaxStreams(3).setAudioAttributes(new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()).build();
        hit = pool.load(context, R.raw.hit, 1); guard = pool.load(context, R.raw.guard, 1);
        skill = pool.load(context, R.raw.skill, 1); heal = pool.load(context, R.raw.heal, 1); victory = pool.load(context, R.raw.victory, 1);
    }

    String status() { return enabled ? "Sound effects on" : "Sound effects off"; }
    void toggle() { enabled = !enabled; settings.edit().putBoolean("sound", enabled).apply(); }
    void play(String action, Game.Scene scene) {
        if (!enabled) return;
        int sound = scene == Game.Scene.VICTORY ? victory : action.equals("guard") ? guard : action.equals("skill") ? skill : action.equals("usePotion") ? heal : hit;
        pool.play(sound, .35f, .35f, 1, 0, 1);
    }
    void close() { pool.release(); }
}
