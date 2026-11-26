package com.veilshard.game;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/** Original vector illustrations and touch interface, rendered entirely offline. */
final class GameView extends View {
    interface Handler { void pressed(String id); String storeStatus(); String soundStatus(); }
    private final Game game;
    private final Handler handler;
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final ArrayList<Hit> hits = new ArrayList<>();
    private final Typeface regular = Typeface.create("sans-serif", Typeface.NORMAL);
    private final Typeface bold = Typeface.create("sans-serif-medium", Typeface.NORMAL);
    private final Typeface display = Typeface.create("serif", Typeface.BOLD);
    private final int ink = Color.rgb(9, 22, 25), panel = Color.rgb(24, 43, 44), line = Color.rgb(61, 85, 79);
    private final int cream = Color.rgb(239, 230, 207), dim = Color.rgb(155, 177, 165), gold = Color.rgb(235, 190, 110);
    private final int mint = Color.rgb(151, 208, 180), red = Color.rgb(220, 123, 106);
    private Bitmap regions, creatures, guardians, hunter;
    private int accessibilityFocus = -1, hovered = -1;
    private long impactAt;
    private final AccessibilityNodeProvider accessibility = new GameAccessibility();
    private float scale, left, top;
    String page = "";
    String notice = "";

    private static final class Hit {
        final RectF rect; final String id, label;
        Hit(float x, float y, float w, float h, String id, String label) { rect = new RectF(x, y, x + w, y + h); this.id = id; this.label = label; }
    }

    GameView(Context context, Game game, Handler handler) {
        super(context);
        this.game = game;
        this.handler = handler;
        try (java.io.InputStream r = context.getAssets().open("regions.png");
             java.io.InputStream m = context.getAssets().open("creatures.png");
             java.io.InputStream b = context.getAssets().open("guardians.png");
             java.io.InputStream h = context.getAssets().open("hunter.png")) {
            regions = BitmapFactory.decodeStream(r); creatures = BitmapFactory.decodeStream(m);
            guardians = BitmapFactory.decodeStream(b); hunter = BitmapFactory.decodeStream(h);
            if (regions == null || creatures == null || guardians == null || hunter == null) throw new java.io.IOException("Image decoding failed");
        } catch (java.io.IOException e) {
            android.util.Log.e("VeilshardArt", "Could not load game artwork", e);
        }
        setFocusable(true);
        setContentDescription("Veilshard. Touch the labelled buttons to play.");
    }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        scale = Math.min(getWidth() / 390f, getHeight() / 844f);
        left = (getWidth() - 390 * scale) / 2;
        top = (getHeight() - 844 * scale) / 2;
        canvas.drawColor(ink);
        canvas.save(); canvas.translate(left, top); canvas.scale(scale, scale);
        hits.clear();
        background(canvas);
        if (!notice.isEmpty()) { drawNotice(canvas); }
        else if (!page.isEmpty()) {
            if (page.equals("build")) build(canvas);
            else if (page.equals("skills")) skills(canvas);
            else if (page.equals("options")) options(canvas);
            else if (page.equals("guide")) guide(canvas);
        } else {
            switch (game.scene) {
                case INTRO: intro(canvas); break;
                case CAMP: camp(canvas); break;
                case FIGHT: fight(canvas); break;
                case VICTORY: victory(canvas); break;
                case DEFEAT: defeat(canvas); break;
                case RELIC: relic(canvas); break;
                case ENDING: ending(canvas); break;
            }
        }
        if (game.scene == Game.Scene.FIGHT && page.isEmpty() && notice.isEmpty() && impactAt > 0) {
            long elapsed = SystemClock.uptimeMillis() - impactAt;
            if (elapsed < 230) {
                p.setStrokeWidth(3); p.setColor(Color.argb((int)(150 * (1 - elapsed / 230f)), 246, 216, 153));
                canvas.drawLine(150, 315, 224, 214, p); canvas.drawLine(174, 327, 248, 226, p);
                postInvalidateOnAnimation();
            }
        }
        canvas.restore();
    }

    private void background(Canvas c) {
        p.setShader(new LinearGradient(0, 0, 390, 844, Color.rgb(12, 29, 32), Color.rgb(5, 16, 20), Shader.TileMode.CLAMP));
        c.drawRect(0, 0, 390, 844, p); p.setShader(null);
        p.setColor(Color.argb(25, 175, 210, 181));
        for (int i = 0; i < 24; i++) {
            float x = (i * 83 + 27) % 390;
            float y = (i * 131 + 40) % 844;
            c.drawCircle(x, y, i % 4 == 0 ? 1.4f : 0.7f, p);
        }
        stroke(c, 16, 16, 374, 828, Color.argb(70, 123, 159, 140), 0.8f, 12);
    }

    private void intro(Canvas c) {
        label(c, "A SOLO MONSTER-HUNTING RPG", 195, 67, 10, mint);
        center(c, "VEILSHARD", 195, 113, 38, cream, display);
        label(c, "THE SKY IS WAITING", 195, 137, 10, gold);
        sceneArt(c, 44, 169, 302, 312, 0, false);
        text(c, "THE SKY WENT QUIET.", 32, 523, 18, cream, display);
        wrap(c, "Four shards of the old sky lie buried beneath the earth. Hunt the creatures that guard them. Grow strong enough to bring the light home.", 32, 548, 324, 14, dim, 21);
        button(c, 32, 733, 326, 58, "begin", "BEGIN YOUR HUNT", "A short journey starts here", true);
        label(c, "PLAY OFFLINE  ·  SAVES AUTOMATICALLY", 195, 817, 9, dim);
    }

    private void camp(Canvas c) {
        header(c, "VEILSHARD", "LEVEL " + game.level);
        labelLeft(c, "THE NEXT HUNT", 27, 89, 10, mint);
        text(c, game.stage < 24 ? Game.ZONES[game.zone()] : "THE DEEP BEYOND", 27, 120, 23, cream, display);
        textRight(c, game.objective(), 362, 117, 10, gold, bold);
        sceneArt(c, 27, 137, 336, 222, game.zone(), false);
        String story = game.stage < 6 ? "The first shard sleeps beneath broken stone." : game.stage < 12 ? "The vault opens where the amber grows." : game.stage < 18 ? "The roots remember a brighter world." : game.stage < 24 ? "One last shard. One last guardian." : "The sky has returned. Deeper hunts remain.";
        text(c, story, 31, 383, 12, dim, regular);
        labelLeft(c, "VITALITY", 29, 416, 9, dim);
        textRight(c, game.health + " / " + game.maxHealth(), 359, 416, 11, cream, bold);
        bar(c, 29, 424, 332, 8, game.health / (float)game.maxHealth(), red);
        labelLeft(c, "LEVEL " + game.level + "  ·  EXPERIENCE", 29, 455, 9, dim);
        textRight(c, game.xp + " / " + game.xpNeeded(), 359, 455, 11, cream, bold);
        bar(c, 29, 463, 332, 6, Math.min(1, game.xp / (float)game.xpNeeded()), mint);
        button(c, 28, 493, 334, 58, "hunt", "HUNT " + (game.bossForStage() ? "THE GUARDIAN" : "A CREATURE"), game.bossForStage() ? "A shard awaits" : "Progress saves after every move", true);
        button(c, 28, 566, 160, 60, "build", "TALENTS" + (game.talentPoints > 0 ? "  •" : ""), game.talentPoints + (game.talentPoints == 1 ? " point available" : " points available"), false);
        button(c, 202, 566, 160, 60, "skills", "DISCIPLINE", Game.DISCIPLINES[game.discipline] + " equipped", false);
        button(c, 28, 638, 160, 56, "rest", "REST  ·  14", "+36 health", false);
        button(c, 202, 638, 160, 56, "potion", "POTION  ·  12", game.potions + " / 3 carried", false);
        text(c, "◈  " + game.shards + " SHARDS", 32, 725, 11, gold, bold);
        textRight(c, "OPTIONS  ⚙", 356, 725, 11, dim, bold);
        hits.add(new Hit(227, 704, 135, 42, "options", "Options"));
        label(c, "YOUR PROGRESS IS SAVED ON THIS DEVICE", 195, 804, 9, dim);
    }

    private void fight(Canvas c) {
        header(c, game.stage < 24 ? Game.ZONES[game.zone()] : "THE DEEP BEYOND", game.objective());
        center(c, game.enemyName().toUpperCase(), 195, 91, 24, cream, display);
        bar(c, 54, 105, 282, 8, game.enemyHealth / (float)game.enemyMax, red);
        center(c, game.enemyHealth + " / " + game.enemyMax + " HP" + (game.enemyWard > 0 ? "   ·   " + game.enemyWard + " WARD" : "") + (game.enemyBleedTurns > 0 ? "   ·   BLEED " + game.enemyBleed : ""), 195, 133, 10, dim, bold);
        sceneArt(c, 27, 151, 336, 223, game.zone(), true);
        c.save();
        Path battleClip = new Path(); battleClip.addRoundRect(27,151,363,374,12,12,Path.Direction.CW); c.clipPath(battleClip);
        monster(c, 220, 296, game.enemyKind, game.zone());
        drawHunter(c, 25, 248, 128, 122);
        c.restore();
        round(c, 28, 384, 334, 58, 10, panel);
        labelLeft(c, "ENEMY INTENT", 42, 403, 9, gold);
        text(c, game.intent(), 42, 425, 14, cream, bold);
        labelLeft(c, "YOUR HEALTH", 30, 465, 9, dim);
        textRight(c, game.health + " / " + game.maxHealth() + (game.shield > 0 ? "   ·   GUARD " + game.shield : "") + (game.poisonTurns > 0 ? "   ·   POISON " + game.poison : ""), 359, 465, 10, cream, bold);
        bar(c, 30, 473, 330, 7, game.health / (float)game.maxHealth(), red);
        labelLeft(c, "FOCUS", 30, 501, 9, dim);
        for (int i = 0; i < 5; i++) { p.setColor(i < game.focus ? gold : line); c.drawCircle(94 + i * 19, 497, 5, p); }
        textRight(c, "POTIONS  " + game.potions + "/3", 359, 502, 10, dim, bold);
        wrap(c, game.log, 31, 526, 328, 11, dim, 15);
        button(c, 28, 565, 160, 64, "strike", "STRIKE", "+" + (1 + game.talents[4]) + " focus  ·  " + game.strikeDamage() + " damage", true);
        button(c, 202, 565, 160, 64, "skill", Game.DISCIPLINES[game.discipline], "2 focus  ·  " + skillShort(), false);
        button(c, 28, 640, 160, 64, "guard", "GUARD", "+1 focus  ·  " + game.guardPower() + " guard", false);
        button(c, 202, 640, 160, 64, "finisher", "FINISHER", "3 focus  ·  " + (game.strikeDamage() * 2 + 4) + " damage", false);
        button(c, 28, 716, 334, 52, "usePotion", "USE POTION  ·  " + game.potions + " LEFT", "Restores " + (30 + game.level * 2) + " health; enemy acts", false);
        label(c, "EVERY MOVE SAVES AUTOMATICALLY", 195, 804, 9, dim);
    }

    private String skillShort() {
        if (game.discipline == 0) return "damage + bleed";
        if (game.discipline == 1) return "damage + 1 focus";
        return "damage + guard";
    }

    private void victory(Canvas c) {
        label(c, "THE HUNT IS OVER", 195, 91, 10, mint);
        center(c, "VICTORY", 195, 143, 38, cream, display);
        sceneArt(c, 50, 179, 290, 245, game.completedZone(), false);
        center(c, "+" + game.lastXp + " EXPERIENCE", 195, 478, 18, cream, bold);
        center(c, "+" + game.lastShards + " SHARDS", 195, 509, 14, gold, bold);
        if (game.levelsGained > 0) center(c, "LEVEL " + game.level + (game.talentPoints > 0 ? "  ·  TALENT POINT READY" : ""), 195, 550, 12, mint, bold);
        center(c, "Recovered health after the hunt.", 195, 596, 12, dim, regular);
        button(c, 31, 730, 328, 60, "continue", game.stage <= 24 && game.stage % 6 == 0 ? "CLAIM A RELIC" : "RETURN TO CAMP", "Your progress has been saved", true);
    }

    private void defeat(Canvas c) {
        label(c, "A HUNT INTERRUPTED", 195, 113, 10, gold);
        center(c, "NOT THE END", 195, 170, 35, cream, display);
        sceneArt(c, 50, 211, 290, 231, game.zone(), false);
        wrap(c, "You found your way back. Your experience and shards are safe; your health is restored and you have at least two potions.", 46, 493, 298, 15, dim, 22);
        button(c, 31, 728, 328, 60, "recover", "RETURN TO CAMP", "Change your build, then try again", true);
    }

    private void relic(Canvas c) {
        label(c, "A SHARD IS FREE", 195, 66, 10, mint);
        center(c, "CHOOSE A RELIC", 195, 112, 28, cream, display);
        center(c, "Keep one. Its power is permanent.", 195, 139, 12, dim, regular);
        for (int i = 0; i < 3; i++) {
            int item = Game.RELIC_OFFERS[game.completedZone()][i];
            float y = 181 + i * 154;
            round(c, 27, y, 336, 131, 12, panel);
            stroke(c, 27, y, 363, y + 131, line, 1, 12);
            crystal(c, 67, y + 93, 0.6f, i == 1 ? mint : gold);
            text(c, Game.RELICS[item], 112, y + 42, 15, cream, bold);
            wrap(c, Game.RELIC_INFO[item], 112, y + 69, 224, 12, dim, 17);
            text(c, "CHOOSE  →", 112, y + 109, 10, gold, bold);
            hits.add(new Hit(27, y, 336, 131, "relic" + i, "Choose " + Game.RELICS[item] + ". " + Game.RELIC_INFO[item]));
        }
        label(c, "EACH GUARDIAN OFFERS A NEW CHOICE", 195, 804, 9, dim);
    }

    private void ending(Canvas c) {
        label(c, "THE FOURTH SHARD", 195, 80, 10, gold);
        center(c, "THE SKY WAKES", 195, 128, 30, cream, display);
        sceneArt(c, 38, 165, 314, 294, 3, false);
        wrap(c, "The shards rise into the quiet sky. Light returns, not all at once, but enough for the world to begin again. Below, the deep is still full of creatures. Your hunt can continue.", 39, 502, 312, 14, dim, 21);
        button(c, 31, 730, 328, 60, "recover", "ENTER THE DEEP", "Continue hunting beyond the story", true);
    }

    private void build(Canvas c) {
        header(c, "TALENTS", game.talentPoints + " POINTS");
        text(c, "Shape your hunter.", 29, 96, 23, cream, display);
        text(c, "One point per level. Choices are permanent.", 29, 122, 12, dim, regular);
        for (int i = 0; i < 6; i++) {
            float y = 148 + i * 88;
            round(c, 27, y, 336, 76, 10, panel);
            text(c, Game.TALENTS[i], 43, y + 25, 13, cream, bold);
            text(c, Game.TALENT_INFO[i], 43, y + 47, 11, dim, regular);
            text(c, "RANK " + game.talents[i] + " / " + Game.TALENT_LIMITS[i], 43, y + 65, 9, mint, bold);
            round(c, 302, y + 16, 42, 42, 8, game.talentPoints > 0 && game.talents[i] < Game.TALENT_LIMITS[i] ? gold : line);
            center(c, "+", 323, y + 46, 25, ink, bold);
            hits.add(new Hit(27, y, 336, 76, "talent" + i, Game.TALENTS[i] + ", rank " + game.talents[i] + " of " + Game.TALENT_LIMITS[i] + ". " + Game.TALENT_INFO[i]));
        }
        button(c, 27, 727, 336, 57, "back", "BACK TO CAMP", "", false);
    }

    private void skills(Canvas c) {
        header(c, "DISCIPLINES", "EQUIP ONE");
        text(c, "A different way to fight.", 29, 98, 21, cream, display);
        wrap(c, "Switch freely at camp. Each skill costs 2 focus and changes your decisions in battle.", 29, 124, 331, 12, dim, 18);
        String[] info = {"Deal damage and inflict bleed for three turns. Strong against enemies that hide behind ward.", "Deal extra damage and regain one focus. A fast, relentless attack style.", "Deal damage and gain guard at the same time. Protect yourself while keeping up pressure."};
        for (int i = 0; i < 3; i++) {
            float y = 181 + i * 156;
            round(c, 27, y, 336, 139, 11, panel);
            stroke(c, 27, y, 363, y + 139, i == game.discipline ? gold : line, 1, 11);
            text(c, Game.DISCIPLINES[i], 44, y + 32, 16, cream, bold);
            textRight(c, i == game.discipline ? "EQUIPPED" : "TAP TO EQUIP", 345, y + 32, 9, i == game.discipline ? gold : mint, bold);
            wrap(c, info[i], 44, y + 62, 295, 12, dim, 18);
            hits.add(new Hit(27, y, 336, 139, "discipline" + i, Game.DISCIPLINES[i] + (i == game.discipline ? ", equipped. " : ". ") + info[i]));
        }
        button(c, 27, 727, 336, 57, "back", "BACK TO CAMP", "", false);
    }

    private void options(Canvas c) {
        header(c, "OPTIONS", "VEILSHARD");
        text(c, "Your game, your pace.", 29, 101, 22, cream, display);
        wrap(c, "No game account. No paid power. The game and your save work offline.", 29, 129, 331, 12, dim, 18);
        button(c, 27, 190, 336, 67, "guide", "HOW TO PLAY", "Combat, focus, talents and saving", false);
        button(c, 27, 271, 336, 67, "buy", "REMOVE ADS", handler.storeStatus(), false);
        button(c, 27, 352, 336, 67, "restore", "RESTORE PURCHASE", "Recover a previous Google Play purchase", false);
        button(c, 27, 433, 336, 67, "privacy", "PRIVACY OPTIONS", "Manage ad consent where required", false);
        button(c, 27, 514, 336, 57, "sound", "SOUND EFFECTS", handler.soundStatus(), false);
        wrap(c, "Ads only appear between completed hunts, never during a fight. A permanent purchase removes ads. Availability depends on Google Play and internet access.", 30, 607, 329, 12, dim, 18);
        button(c, 27, 727, 336, 57, "back", "BACK TO CAMP", "", false);
    }

    private void guide(Canvas c) {
        header(c, "FIELD GUIDE", "HOW TO PLAY");
        text(c, "Read. Strike. Grow.", 29, 99, 22, cream, display);
        String[] titles = {"01  READ THE INTENT", "02  BUILD FOCUS", "03  MAKE A BUILD", "04  KEEP THE HUNT"};
        String[] body = {"The enemy tells you its next move. Guard before a heavy attack; strike when it prepares or heals.", "Strike or guard to gain focus. Spend it on your discipline or a powerful finisher. A potion also takes a turn.", "Spend level-up points on talents. Choose a permanent relic after each guardian. Switch disciplines at camp.", "Each move is saved locally. Losing a fight keeps your experience and shards, and restores you for another attempt."};
        for (int i = 0; i < 4; i++) {
            float y = 144 + i * 133;
            round(c, 27, y, 336, 117, 10, panel);
            text(c, titles[i], 42, y + 27, 12, gold, bold);
            wrap(c, body[i], 42, y + 51, 304, 12, dim, 17);
        }
        button(c, 27, 727, 336, 57, "options", "BACK TO OPTIONS", "", false);
    }

    private void drawNotice(Canvas c) {
        center(c, "VEILSHARD", 195, 200, 32, cream, display);
        wrap(c, notice, 37, 282, 316, 15, cream, 22);
        button(c, 31, 690, 328, 60, "dismiss", "OK", "", true);
    }

    private void header(Canvas c, String title, String right) {
        text(c, title, 28, 49, 11, cream, bold);
        textRight(c, right, 361, 49, 10, gold, bold);
        p.setColor(line); p.setStrokeWidth(1); c.drawLine(28, 61, 362, 61, p);
    }

    private void button(Canvas c, float x, float y, float w, float h, String id, String title, String subtitle, boolean primary) {
        round(c, x, y, w, h, 10, primary ? gold : panel);
        if (!primary) stroke(c, x, y, x + w, y + h, line, 1, 10);
        center(c, title, x + w / 2, y + (subtitle.isEmpty() ? h / 2 + 5 : h / 2 - 2), 12, primary ? ink : cream, bold);
        if (!subtitle.isEmpty()) center(c, subtitle, x + w / 2, y + h / 2 + 16, 9, primary ? Color.rgb(67, 63, 43) : dim, regular);
        hits.add(new Hit(x, y, w, h, id, title + (subtitle.isEmpty() ? "" : ". " + subtitle)));
    }

    private void sceneArt(Canvas c, float x, float y, float w, float h, int zone, boolean battle) {
        c.save();
        Path clip = new Path(); clip.addRoundRect(x, y, x+w, y+h, 12, 12, Path.Direction.CW); c.clipPath(clip);
        if (regions != null) {
            int cellWidth = regions.getWidth()/2, cellHeight = regions.getHeight()/2;
            Rect src = new Rect((zone%2)*cellWidth, (zone/2)*cellHeight, (zone%2+1)*cellWidth, (zone/2+1)*cellHeight);
            p.setColor(Color.WHITE); p.setFilterBitmap(true);
            c.drawBitmap(regions, src, new RectF(x,y,x+w,y+h), p);
            if (battle) { p.setColor(Color.argb(90, 3, 17, 19)); c.drawRect(x,y,x+w,y+h,p); }
            else drawHunter(c, x+w*.04f, y+h*.38f, h*.60f, h*.57f);
            c.restore();
            stroke(c,x,y,x+w,y+h,Color.argb(110,139,174,148),1,12);
            return;
        }
        int[] sky = {Color.rgb(31, 69, 64), Color.rgb(87, 66, 50), Color.rgb(45, 72, 69), Color.rgb(53, 52, 76)};
        int[] light = {Color.rgb(141, 191, 151), Color.rgb(228, 167, 96), Color.rgb(148, 188, 142), Color.rgb(183, 166, 206)};
        p.setShader(new LinearGradient(x, y, x, y+h, sky[zone], Color.rgb(12, 32, 34), Shader.TileMode.CLAMP)); c.drawRect(x,y,x+w,y+h,p); p.setShader(null);
        float cx=x+w*.67f, cy=y+h*.34f;
        p.setShader(new RadialGradient(cx,cy,w*.4f,Color.argb(95,Color.red(light[zone]),Color.green(light[zone]),Color.blue(light[zone])),Color.TRANSPARENT,Shader.TileMode.CLAMP)); c.drawCircle(cx,cy,w*.4f,p); p.setShader(null);
        p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(1.2f); p.setColor(Color.argb(135, 230,220,178)); c.drawCircle(cx,cy,w*.17f,p); c.drawCircle(cx,cy,w*.19f,p); p.setStyle(Paint.Style.FILL);
        Path ridge = new Path(); ridge.moveTo(x,y+h*.73f); ridge.lineTo(x+w*.18f,y+h*.43f); ridge.lineTo(x+w*.35f,y+h*.67f); ridge.lineTo(x+w*.52f,y+h*.42f); ridge.lineTo(x+w*.76f,y+h*.7f); ridge.lineTo(x+w*.91f,y+h*.49f); ridge.lineTo(x+w,y+h*.62f); ridge.lineTo(x+w,y+h); ridge.lineTo(x,y+h); ridge.close(); p.setColor(Color.argb(180,12,38,37)); c.drawPath(ridge,p);
        Path ground = new Path(); ground.moveTo(x,y+h*.86f); ground.lineTo(x+w*.25f,y+h*.75f); ground.lineTo(x+w*.54f,y+h*.88f); ground.lineTo(x+w*.78f,y+h*.73f); ground.lineTo(x+w,y+h*.82f); ground.lineTo(x+w,y+h); ground.lineTo(x,y+h); ground.close(); p.setColor(Color.rgb(15,37,36)); c.drawPath(ground,p);
        crystal(c,x+w*.12f,y+h*.91f,w/430f,light[zone]);
        crystal(c,x+w*.88f,y+h*.92f,w/490f,light[zone]);
        if (!battle) hero(c,x+w*.42f,y+h*.83f,w/330f);
        c.restore();
        stroke(c,x,y,x+w,y+h,Color.argb(110,139,174,148),1,12);
    }

    private void crystal(Canvas c, float x, float y, float s, int color) {
        p.setColor(color); Path a = new Path(); a.moveTo(x,y); a.lineTo(x-22*s,y-27*s); a.lineTo(x-10*s,y-64*s); a.lineTo(x+5*s,y-24*s); a.lineTo(x+20*s,y-46*s); a.lineTo(x+25*s,y-5*s); a.close(); c.drawPath(a,p);
        p.setColor(Color.argb(125,20,47,43)); Path b=new Path(); b.moveTo(x,y); b.lineTo(x-10*s,y-64*s); b.lineTo(x+5*s,y-24*s); b.close(); c.drawPath(b,p);
    }

    private void hero(Canvas c,float x,float y,float s) {
        p.setColor(Color.rgb(225,191,132)); c.drawCircle(x,y-57*s,8*s,p);
        Path cloak=new Path(); cloak.moveTo(x,y-52*s); cloak.lineTo(x-18*s,y-3*s); cloak.lineTo(x+15*s,y); cloak.lineTo(x+11*s,y-44*s); cloak.close(); p.setColor(Color.rgb(34,48,47)); c.drawPath(cloak,p);
        p.setColor(Color.rgb(199,160,101)); c.drawRect(x+4*s,y-42*s,x+8*s,y-4*s,p);
        p.setStrokeWidth(3*s); p.setColor(cream); c.drawLine(x+14*s,y-45*s,x+28*s,y-4*s,p);
    }

    private void monster(Canvas c,float x,float y,int kind,int zone) {
        if (creatures != null) {
            Bitmap atlas = kind == 3 && guardians != null ? guardians : creatures;
            int cell = kind == 3 && guardians != null ? zone : kind;
            int cellWidth = atlas.getWidth()/2, cellHeight = atlas.getHeight()/2;
            Rect src = new Rect((cell%2)*cellWidth, (cell/2)*cellHeight, (cell%2+1)*cellWidth, (cell/2+1)*cellHeight);
            p.setColor(Color.WHITE); p.setFilterBitmap(true);
            if (atlas == guardians) {
                if (cell < 2) src.bottom -= 35; else src.top -= 25;
                if (cell % 2 == 1) src.left += 64;
                c.drawBitmap(atlas, src, new RectF(x-125,y-130,x+125,y+78), p);
            } else c.drawBitmap(atlas, src, new RectF(x-145,y-128,x+145,y+66), p);
            return;
        }
        int[] colors={Color.rgb(165,188,158),Color.rgb(202,151,98),Color.rgb(157,185,158),Color.rgb(175,156,194)};
        int col=colors[zone]; float bob=(float)Math.sin(SystemClock.uptimeMillis()/900.0)*2; y+=bob;
        p.setColor(Color.argb(110,0,0,0)); c.drawOval(x-70,y+43,x+70,y+58,p);
        p.setColor(col); Path shape=new Path();
        if(kind==0){
            shape.moveTo(x-61,y+21);shape.lineTo(x-48,y-32);shape.lineTo(x-28,y-24);shape.lineTo(x-13,y-52);shape.lineTo(x+9,y-31);shape.lineTo(x+38,y-45);shape.lineTo(x+62,y+16);shape.lineTo(x+39,y+37);shape.lineTo(x-37,y+37);shape.close();
        }else if(kind==1){
            shape.moveTo(x-64,y+36);shape.lineTo(x-71,y-25);shape.lineTo(x-55,y-58);shape.lineTo(x-35,y-37);shape.lineTo(x-17,y-55);shape.lineTo(x+19,y-55);shape.lineTo(x+38,y-37);shape.lineTo(x+55,y-62);shape.lineTo(x+70,y-24);shape.lineTo(x+65,y+36);shape.close();
        }else if(kind==2){
            shape.moveTo(x-59,y+38);shape.cubicTo(x-83,y-15,x-44,y-57,x-5,y-50);shape.cubicTo(x+52,y-65,x+81,y-16,x+56,y+38);shape.lineTo(x+29,y+24);shape.lineTo(x,y+43);shape.lineTo(x-24,y+24);shape.close();
        }else{
            shape.moveTo(x-76,y+42);shape.lineTo(x-68,y-32);shape.lineTo(x-86,y-70);shape.lineTo(x-42,y-50);shape.lineTo(x-25,y-88);shape.lineTo(x,y-57);shape.lineTo(x+25,y-88);shape.lineTo(x+42,y-50);shape.lineTo(x+86,y-70);shape.lineTo(x+68,y-32);shape.lineTo(x+76,y+42);shape.close();
        }
        c.drawPath(shape,p);
        p.setColor(Color.argb(130,19,42,40)); Path facet=new Path(); facet.moveTo(x,y-47);facet.lineTo(x-29,y+17);facet.lineTo(x,y+37);facet.lineTo(x+29,y+17);facet.close();c.drawPath(facet,p);
        p.setColor(Color.rgb(21,39,38)); c.drawCircle(x-22,y-8,8,p);c.drawCircle(x+22,y-8,8,p);
        p.setColor(gold);c.drawCircle(x-22,y-8,3,p);c.drawCircle(x+22,y-8,3,p);
        p.setColor(Color.rgb(26,44,42));c.drawRoundRect(x-12,y+18,x+12,y+22,3,3,p);
    }

    private void drawHunter(Canvas c,float x,float y,float w,float h) {
        if (hunter == null) return;
        p.setColor(Color.WHITE); p.setFilterBitmap(true);
        c.drawBitmap(hunter, null, new RectF(x,y,x+w,y+h), p);
    }

    private void round(Canvas c,float x,float y,float w,float h,float r,int color){p.setStyle(Paint.Style.FILL);p.setColor(color);c.drawRoundRect(x,y,x+w,y+h,r,r,p);}
    private void stroke(Canvas c,float x,float y,float x2,float y2,int color,float width,float r){p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(width);p.setColor(color);c.drawRoundRect(x,y,x2,y2,r,r,p);p.setStyle(Paint.Style.FILL);}
    private void bar(Canvas c,float x,float y,float w,float h,float fraction,int color){round(c,x,y,w,h,h/2,Color.rgb(43,62,60));round(c,x,y,Math.max(0,w*Math.max(0,Math.min(1,fraction))),h,h/2,color);}
    private void text(Canvas c,String value,float x,float y,float size,int color,Typeface face){p.setTypeface(face);p.setTextSize(size);p.setColor(color);p.setStyle(Paint.Style.FILL);c.drawText(value,x,y,p);}
    private void center(Canvas c,String value,float x,float y,float size,int color,Typeface face){p.setTypeface(face);p.setTextSize(size);text(c,value,x-p.measureText(value)/2,y,size,color,face);}
    private void textRight(Canvas c,String value,float x,float y,float size,int color,Typeface face){p.setTypeface(face);p.setTextSize(size);text(c,value,x-p.measureText(value),y,size,color,face);}
    private void label(Canvas c,String value,float x,float y,float size,int color){center(c,value,x,y,size,color,bold);}
    private void labelLeft(Canvas c,String value,float x,float y,float size,int color){text(c,value,x,y,size,color,bold);}
    private void wrap(Canvas c,String value,float x,float y,float width,float size,int color,float leading){
        p.setTypeface(regular);p.setTextSize(size);StringBuilder lineText=new StringBuilder();
        for(String word:value.split(" ")){String candidate=lineText.length()==0?word:lineText+" "+word;if(p.measureText(candidate)>width&&lineText.length()>0){text(c,lineText.toString(),x,y,size,color,regular);y+=leading;lineText.setLength(0);}if(lineText.length()>0)lineText.append(' ');lineText.append(word);}if(lineText.length()>0)text(c,lineText.toString(),x,y,size,color,regular);
    }

    @Override public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_UP) {
            float x=(event.getX()-left)/scale, y=(event.getY()-top)/scale;
            for(int i=hits.size()-1;i>=0;i--) if(hits.get(i).rect.contains(x,y)){performClick();handler.pressed(hits.get(i).id);accessibilityFocus=-1;invalidate();sendAccessibilityEvent(AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED);return true;}
        }
        return true;
    }
    @Override public boolean performClick(){super.performClick();return true;}
    void combatFeedback() { impactAt = SystemClock.uptimeMillis(); performHapticFeedback(android.view.HapticFeedbackConstants.KEYBOARD_TAP); invalidate(); }

    @Override public AccessibilityNodeProvider getAccessibilityNodeProvider() { return accessibility; }

    private String accessibleStatus() {
        if (!notice.isEmpty()) return notice;
        if (page.equals("build")) return "Talents. " + game.talentPoints + " points available.";
        if (page.equals("skills")) return "Choose a discipline. " + Game.DISCIPLINES[game.discipline] + " equipped.";
        if (page.equals("options")) return "Options. " + handler.storeStatus();
        if (page.equals("guide")) return "Field guide. Enemies announce their next move. Strike or guard to build focus. Skills cost two focus, and finishers cost three. Potions take a turn. Earn experience and spend talent points. Progress saves after each move.";
        switch (game.scene) {
            case INTRO: return "Veilshard. Four shards of the old sky lie buried beneath the earth. Hunt their guardians and bring the light home.";
            case CAMP: return "Camp. " + (game.stage < 24 ? Game.ZONES[game.zone()] : "The deep beyond") + ". " + game.objective() + ". Level " + game.level + ". Health " + game.health + " of " + game.maxHealth() + ". " + game.shards + " shards. " + game.talentPoints + " talent points.";
            case FIGHT: return game.enemyName() + ". Enemy health " + game.enemyHealth + " of " + game.enemyMax + (game.enemyWard > 0 ? ", ward " + game.enemyWard : "") + (game.enemyBleedTurns > 0 ? ", bleeding " + game.enemyBleed + " for " + game.enemyBleedTurns + " turns" : "") + ". Enemy intent: " + game.intent() + ". Your health " + game.health + " of " + game.maxHealth() + (game.shield > 0 ? ", guard " + game.shield : "") + (game.poisonTurns > 0 ? ", poison " + game.poison + " for " + game.poisonTurns + " turns" : "") + ". Focus " + game.focus + " of 5. " + game.log;
            case VICTORY: return "Victory. Gained " + game.lastXp + " experience and " + game.lastShards + " shards.";
            case DEFEAT: return "You escaped. Experience and shards are safe, and your health is restored.";
            case RELIC: return "Choose one permanent relic.";
            case ENDING: return "The fourth shard is free. The sky wakes. You may continue into the deep.";
            default: return "Veilshard";
        }
    }

    private void virtualEvent(int id, int type) {
        if (getParent() == null || id < 0 || id > hits.size()) return;
        AccessibilityEvent event = AccessibilityEvent.obtain(type);
        event.setPackageName(getContext().getPackageName());
        event.setClassName(id == 0 ? "android.view.View" : "android.widget.Button");
        event.setSource(this, id);
        event.getText().add(id == 0 ? accessibleStatus() : hits.get(id-1).label);
        getParent().requestSendAccessibilityEvent(this, event);
    }

    @Override public boolean dispatchHoverEvent(MotionEvent event) {
        AccessibilityManager manager = (AccessibilityManager)getContext().getSystemService(Context.ACCESSIBILITY_SERVICE);
        if (manager != null && manager.isEnabled() && manager.isTouchExplorationEnabled()) {
            int action = event.getAction();
            if (action == MotionEvent.ACTION_HOVER_ENTER || action == MotionEvent.ACTION_HOVER_MOVE) {
                float x=(event.getX()-left)/scale, y=(event.getY()-top)/scale; int target=0;
                for (int i=hits.size()-1;i>=0;i--) if (hits.get(i).rect.contains(x,y)) { target=i+1; break; }
                if (target != hovered) { virtualEvent(target,AccessibilityEvent.TYPE_VIEW_HOVER_ENTER); virtualEvent(hovered,AccessibilityEvent.TYPE_VIEW_HOVER_EXIT); hovered=target; }
                return true;
            }
            if (action == MotionEvent.ACTION_HOVER_EXIT) { virtualEvent(hovered,AccessibilityEvent.TYPE_VIEW_HOVER_EXIT); hovered=-1; return true; }
        }
        return super.dispatchHoverEvent(event);
    }

    private final class GameAccessibility extends AccessibilityNodeProvider {
        @Override public AccessibilityNodeInfo createAccessibilityNodeInfo(int id) {
            if (id == View.NO_ID) {
                AccessibilityNodeInfo host = AccessibilityNodeInfo.obtain(GameView.this);
                onInitializeAccessibilityNodeInfo(host);
                host.setContentDescription(null);
                host.setClassName("android.view.ViewGroup");
                host.addChild(GameView.this, 0);
                for (int i=0;i<hits.size();i++) host.addChild(GameView.this,i+1);
                return host;
            }
            if (id < 0 || id > hits.size()) return null;
            AccessibilityNodeInfo info = AccessibilityNodeInfo.obtain();
            info.setPackageName(getContext().getPackageName()); info.setSource(GameView.this,id); info.setParent(GameView.this);
            info.setClassName(id==0?"android.view.View":"android.widget.Button");
            info.setContentDescription(id==0?accessibleStatus():hits.get(id-1).label);
            info.setEnabled(true); info.setVisibleToUser(isShown()); info.setFocusable(true);
            if(id>0){info.setClickable(true);info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);}
            info.setAccessibilityFocused(id==accessibilityFocus);
            info.addAction(id==accessibilityFocus?AccessibilityNodeInfo.AccessibilityAction.ACTION_CLEAR_ACCESSIBILITY_FOCUS:AccessibilityNodeInfo.AccessibilityAction.ACTION_ACCESSIBILITY_FOCUS);
            RectF area=id==0?new RectF(20,65,370,145):hits.get(id-1).rect;
            Rect parent=new Rect((int)(left+area.left*scale),(int)(top+area.top*scale),(int)(left+area.right*scale),(int)(top+area.bottom*scale));
            info.setBoundsInParent(parent);
            int[] location=new int[2];getLocationOnScreen(location);Rect screen=new Rect(parent);screen.offset(location[0],location[1]);info.setBoundsInScreen(screen);
            return info;
        }
        @Override public boolean performAction(int id,int action,Bundle args) {
            if(id<0||id>hits.size())return false;
            if(action==AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS){accessibilityFocus=id;virtualEvent(id,AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED);return true;}
            if(action==AccessibilityNodeInfo.ACTION_CLEAR_ACCESSIBILITY_FOCUS){accessibilityFocus=-1;virtualEvent(id,AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUS_CLEARED);return true;}
            if(action==AccessibilityNodeInfo.ACTION_CLICK&&id>0){String selected=hits.get(id-1).id;virtualEvent(id,AccessibilityEvent.TYPE_VIEW_CLICKED);handler.pressed(selected);accessibilityFocus=-1;invalidate();sendAccessibilityEvent(AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED);return true;}
            return false;
        }
    }
}
