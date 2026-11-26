package com.veilshard.game;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import java.io.IOException;

public final class MainActivity extends Activity implements GameView.Handler, Monetization.Listener {
    private Game game;
    private SaveStore saves;
    private GameView view;
    private Monetization commerce;
    private GameAudio audio;
    private boolean saveFailed;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        immersive();
        saves = new SaveStore(this);
        try {
            game = saves.load();
        } catch (IOException e) {
            Log.e("VeilshardSave", "Could not load save", e);
            new AlertDialog.Builder(this).setTitle("Save could not be read")
                    .setMessage("Both local save copies could not be read. Your files were left untouched. Close the game and keep the app installed while recovering the files.")
                    .setCancelable(false).setPositiveButton("Close", (dialog, which) -> finish()).show();
            return;
        }
        view = new GameView(this, game, this);
        setContentView(view);
        audio = new GameAudio(this);
        if (saves.recovered) view.notice = "The latest save was damaged, so your previous local save was recovered. A small amount of recent progress may be missing.";
        commerce = new Monetization(this, this);
    }

    private void immersive() {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
    }

    @Override protected void onResume() { super.onResume(); immersive(); if (commerce != null) commerce.onResume(); }
    @Override protected void onDestroy() { if (commerce != null) commerce.close(); if (audio != null) audio.close(); super.onDestroy(); }

    @Override public void onBackPressed() {
        if (view == null) { super.onBackPressed(); return; }
        if (!view.notice.isEmpty()) view.notice = "";
        else if (view.page.equals("guide")) view.page = "options";
        else if (!view.page.isEmpty()) view.page = "";
        else { moveTaskToBack(true); return; }
        view.invalidate();
    }

    @Override public void pressed(String id) {
        if (id.equals("dismiss")) { view.notice = ""; return; }
        if (saveFailed && !save()) return;
        boolean changed = false, adAfter = false;
        if (id.equals("begin") || id.equals("recover")) { game.enterCamp(); changed = true; }
        else if (id.equals("hunt")) { game.startFight(); changed = true; }
        else if (id.equals("continue")) { game.continueAfterVictory(); changed = true; adAfter = true; }
        else if (id.equals("strike")) changed = game.act(Game.Action.STRIKE);
        else if (id.equals("skill")) changed = game.act(Game.Action.SKILL);
        else if (id.equals("guard")) changed = game.act(Game.Action.GUARD);
        else if (id.equals("finisher")) changed = game.act(Game.Action.FINISHER);
        else if (id.equals("usePotion")) changed = game.act(Game.Action.POTION);
        else if (id.startsWith("relic")) changed = game.chooseRelic(Integer.parseInt(id.substring(5)));
        else if (id.startsWith("talent")) {
            changed = game.spendTalent(Integer.parseInt(id.substring(6)));
            if (!changed) message(game.talentPoints == 0 ? "Earn a level to gain another talent point." : "That talent has reached its maximum rank.");
        } else if (id.startsWith("discipline")) changed = game.chooseDiscipline(Integer.parseInt(id.substring(10)));
        else if (id.equals("rest")) {
            changed = game.rest();
            if (!changed) message(game.health == game.maxHealth() ? "Your health is already full." : "You need 14 shards to rest.");
        } else if (id.equals("potion")) {
            changed = game.buyPotion();
            if (!changed) message(game.potions >= 3 ? "You can carry up to three potions." : "You need 12 shards for a potion.");
        } else if (id.equals("build") || id.equals("skills") || id.equals("options") || id.equals("guide")) view.page = id;
        else if (id.equals("back")) view.page = "";
        else if (id.equals("buy") && commerce != null) commerce.buy();
        else if (id.equals("restore") && commerce != null) commerce.restore();
        else if (id.equals("privacy") && commerce != null) commerce.privacy();
        else if (id.equals("sound") && audio != null) audio.toggle();
        if (changed) {
            boolean saved = save();
            if (id.equals("strike") || id.equals("skill") || id.equals("guard") || id.equals("finisher") || id.equals("usePotion")) {
                view.combatFeedback(); if (audio != null) audio.play(id, game.scene);
            }
            if (saved && adAfter && commerce != null) commerce.afterVictory(game.kills);
        }
    }

    private boolean save() {
        try { saves.save(game); saveFailed = false; return true; }
        catch (Exception e) {
            saveFailed = true;
            Log.e("VeilshardSave", "Could not save progress", e);
            view.notice = "Progress could not be saved. Free device storage or fix the storage problem, then tap a game action to retry. Do not close the app until saving succeeds.";
            view.invalidate();
            return false;
        }
    }

    @Override public String storeStatus() { return commerce == null ? "Connecting to Google Play" : commerce.status(); }
    @Override public String soundStatus() { return audio == null ? "Sound effects on" : audio.status(); }
    @Override public void changed() { if (view != null) runOnUiThread(view::invalidate); }
    @Override public void message(String text) { if (view != null) runOnUiThread(() -> { view.notice = text; view.invalidate(); }); }
}
