package com.veilshard.game;

import android.content.Context;
import android.util.AtomicFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/** Atomic primary plus a separately written, validated previous generation. */
final class SaveStore {
    private static final class InvalidSaveException extends IOException {
        InvalidSaveException(String message) { super(message); }
    }
    private final AtomicFile primary;
    private final AtomicFile backup;
    boolean recovered;

    SaveStore(Context context) {
        primary = new AtomicFile(new File(context.getFilesDir(), "veilshard-save.json"));
        backup = new AtomicFile(new File(context.getFilesDir(), "veilshard-save-backup.json"));
    }

    Game load() throws IOException {
        recovered = false;
        boolean primaryExists = primary.getBaseFile().exists() || new File(primary.getBaseFile().getPath() + ".bak").exists();
        boolean backupExists = backup.getBaseFile().exists() || new File(backup.getBaseFile().getPath() + ".bak").exists();
        if (!primaryExists && !backupExists) return new Game();
        try { return decode(read(primary)); } catch (Exception primaryError) {
            try {
                Game game = decode(read(backup));
                recovered = true;
                return game;
            } catch (Exception backupError) {
                throw new IOException("Both save copies could not be read. Your files were kept intact.", primaryError);
            }
        }
    }

    void save(Game game) throws IOException {
        game.validate();
        byte[] data;
        try { data = encode(game).toString().getBytes(StandardCharsets.UTF_8); }
        catch (JSONException e) { throw new IOException("Could not encode save", e); }
        // Never replace the good backup with a corrupt primary.
        try {
            byte[] old = read(primary);
            decode(old);
            write(backup, old);
        } catch (java.io.FileNotFoundException ignored) {
            // First save: no previous generation exists yet.
        } catch (JSONException | IllegalArgumentException | InvalidSaveException ignored) {
            // Recovery from backup: retain it until a valid primary has been written.
        }
        write(primary, data);
    }

    private byte[] read(AtomicFile file) throws IOException {
        try (FileInputStream in = file.openRead()) {
            byte[] bytes = new byte[(int) Math.min(file.getBaseFile().length() + 1, 1024 * 1024)];
            int used = 0, count;
            while (used < bytes.length && (count = in.read(bytes, used, bytes.length - used)) != -1) used += count;
            if (used == bytes.length && in.read() != -1) throw new InvalidSaveException("Save file is too large");
            return java.util.Arrays.copyOf(bytes, used);
        }
    }

    private void write(AtomicFile file, byte[] data) throws IOException {
        FileOutputStream out = file.startWrite();
        try { out.write(data); file.finishWrite(out); }
        catch (IOException | RuntimeException e) { file.failWrite(out); throw e; }
    }

    private JSONObject encode(Game g) throws JSONException {
        JSONObject j = new JSONObject();
        j.put("version", 1); j.put("scene", g.scene.name()); j.put("stage", g.stage);
        j.put("level", g.level); j.put("xp", g.xp); j.put("talentPoints", g.talentPoints);
        j.put("shards", g.shards); j.put("health", g.health); j.put("potions", g.potions);
        j.put("discipline", g.discipline); j.put("defeats", g.defeats); j.put("kills", g.kills);
        j.put("talents", new JSONArray(g.talents)); j.put("relics", new JSONArray(g.relics));
        j.put("enemyKind", g.enemyKind); j.put("enemyHealth", g.enemyHealth); j.put("enemyMax", g.enemyMax);
        j.put("enemyWard", g.enemyWard); j.put("enemyTurn", g.enemyTurn); j.put("enemyBleed", g.enemyBleed);
        j.put("enemyBleedTurns", g.enemyBleedTurns); j.put("focus", g.focus); j.put("shield", g.shield);
        j.put("poison", g.poison); j.put("poisonTurns", g.poisonTurns); j.put("log", g.log);
        j.put("lastXp", g.lastXp); j.put("lastShards", g.lastShards); j.put("levelsGained", g.levelsGained);
        return j;
    }

    private Game decode(byte[] bytes) throws JSONException {
        JSONObject j = new JSONObject(new String(bytes, StandardCharsets.UTF_8));
        if (j.getInt("version") != 1) throw new IllegalArgumentException("Unsupported save version");
        Game g = new Game();
        g.scene = Game.Scene.valueOf(j.getString("scene")); g.stage = j.getInt("stage");
        g.level = j.getInt("level"); g.xp = j.getInt("xp"); g.talentPoints = j.getInt("talentPoints");
        g.shards = j.getInt("shards"); g.health = j.getInt("health"); g.potions = j.getInt("potions");
        g.discipline = j.getInt("discipline"); g.defeats = j.getInt("defeats"); g.kills = j.getInt("kills");
        g.talents = array(j.getJSONArray("talents")); g.relics = array(j.getJSONArray("relics"));
        g.enemyKind = j.getInt("enemyKind"); g.enemyHealth = j.getInt("enemyHealth"); g.enemyMax = j.getInt("enemyMax");
        g.enemyWard = j.getInt("enemyWard"); g.enemyTurn = j.getInt("enemyTurn"); g.enemyBleed = j.getInt("enemyBleed");
        g.enemyBleedTurns = j.getInt("enemyBleedTurns"); g.focus = j.getInt("focus"); g.shield = j.getInt("shield");
        g.poison = j.getInt("poison"); g.poisonTurns = j.getInt("poisonTurns"); g.log = j.getString("log");
        g.lastXp = j.getInt("lastXp"); g.lastShards = j.getInt("lastShards"); g.levelsGained = j.getInt("levelsGained");
        g.validate();
        return g;
    }

    private int[] array(JSONArray a) throws JSONException {
        if (a.length() != 6) throw new IllegalArgumentException("Invalid save array");
        int[] result = new int[6];
        for (int i = 0; i < 6; i++) result[i] = a.getInt(i);
        return result;
    }
}
