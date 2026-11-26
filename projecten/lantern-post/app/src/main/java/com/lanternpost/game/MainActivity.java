package com.lanternpost.game;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.HapticFeedbackConstants;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * A native, offline game. The board is drawn as a game surface instead of being
 * assembled from hundreds of Android views, so its controls work on any screen.
 */
public final class MainActivity extends Activity {
    private static final String[] DELIVERY_NOTES = {
            "A birthday wish found its way home.",
            "A small thank-you for a bowl of soup.",
            "A note from a friend, across the river.",
            "A recipe shared with the next street.",
            "A reminder that someone is thinking of you.",
            "A drawing meant for a kitchen wall.",
            "An invitation to tea after the rain.",
            "A story waiting to be read at bedtime.",
            "A seed packet and a promise of spring.",
            "A long-overdue hello, safely delivered."
    };
    private GameView gameView;
    private SoundPool sounds;
    private int stepSound, collectSound, flareSound, hurtSound, successSound;
    private Monetization monetization;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            window.getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
        }
        window.setStatusBarColor(Color.TRANSPARENT);
        window.setNavigationBarColor(Color.TRANSPARENT);
        sounds = new SoundPool.Builder().setMaxStreams(4).setAudioAttributes(
                new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()).build();
        stepSound = sounds.load(this, R.raw.step, 1);
        collectSound = sounds.load(this, R.raw.collect, 1);
        flareSound = sounds.load(this, R.raw.flare, 1);
        hurtSound = sounds.load(this, R.raw.hurt, 1);
        successSound = sounds.load(this, R.raw.success, 1);
        gameView = new GameView(this);
        setContentView(gameView);
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                    android.window.OnBackInvokedDispatcher.PRIORITY_DEFAULT,
                    () -> { if (!gameView.goBack()) finish(); });
        }
        monetization = new Monetization(this, () -> {
            if (gameView != null) gameView.postInvalidate();
        });
        monetization.initialize();
    }

    @Override protected void onResume() {
        super.onResume();
        if (monetization != null) monetization.onResume();
    }

    @Override protected void onPause() {
        if (gameView != null) gameView.save();
        super.onPause();
    }

    @Override protected void onDestroy() {
        if (monetization != null) monetization.destroy();
        if (sounds != null) sounds.release();
        super.onDestroy();
    }

    // Android 13+ uses the OnBackInvokedDispatcher registered above.
    @android.annotation.SuppressLint("GestureBackNavigation")
    @Override public void onBackPressed() {
        if (gameView == null || !gameView.goBack()) super.onBackPressed();
    }

    private void sound(int id) {
        if (gameView != null && gameView.settings.getBoolean("sound", true))
            sounds.play(id, 0.55f, 0.55f, 1, 0, 1);
    }

    private enum Screen { HOME, PLAY, PAUSE, HELP, WIN, LOSE, JOURNAL, SETTINGS }

    private final class GameView extends View {
        private final SharedPreferences settings;
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
        private final Random random = new Random();
        private final ArrayList<Hit> hits = new ArrayList<>();
        private final AccessibilityNodeProvider accessibility = new GameAccessibility();
        private final Typeface display;
        private final Typeface body = Typeface.create("sans-serif", Typeface.NORMAL);
        private final Typeface bold = Typeface.create("sans-serif-medium", Typeface.NORMAL);
        private Bitmap village;
        private String villageVariant;
        private final Bitmap courier;
        private final Bitmap courierToken;
        private final Bitmap shadowToken;
        private final Bitmap treeToken;
        private GameState game;
        private Screen screen = Screen.HOME;
        private Screen settingsReturn = Screen.HOME;
        private Screen helpReturn = Screen.PLAY;
        private String notice = "";
        private boolean saveFailed;
        private boolean transitioning;
        private float scale = 1, viewHeight, insetTop, insetBottom, contentLeft;
        private float textScale = 1;
        private float boardX, boardY, cell;
        private float downX, downY;
        private Hit pressedHit;
        private Screen pressedScreen;
        private boolean pressedControl;
        private int previousX, previousY;
        private final int[] previousShadowX = new int[2];
        private final int[] previousShadowY = new int[2];
        private long moveStarted;
        private long hintUntil;
        private String gameHint = "";
        private int accessibilityFocus = View.NO_ID;
        private int hoveredNode = View.NO_ID;

        private final int ink = Color.rgb(13, 31, 39);
        private final int cream = Color.rgb(255, 241, 213);
        private final int muted = Color.rgb(187, 206, 197);
        private final int amber = Color.rgb(244, 190, 104);
        private final int rose = Color.rgb(242, 128, 111);
        private final int outline = Color.rgb(92, 129, 130);

        GameView(Context context) {
            super(context);
            settings = getSharedPreferences("lantern_post", MODE_PRIVATE);
            textScale = Math.max(1, Math.min(1.4f, getResources().getConfiguration().fontScale));
            setFocusable(true);
            setClickable(true);
            setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_YES);
            Typeface loaded;
            try { loaded = Typeface.createFromAsset(getAssets(), "fraunces.ttf"); }
            catch (RuntimeException ignored) { loaded = Typeface.create("serif", Typeface.BOLD); }
            display = loaded;
            updateVillage();
            int screenPixels = getResources().getDisplayMetrics().widthPixels;
            courier = bitmap("courier.png", screenPixels > 1200 ? 1 : 2);
            int tokenSample = screenPixels > 1800 ? 2 : 4;
            courierToken = bitmap("courier-token.png", tokenSample);
            shadowToken = bitmap("shadow-token.png", tokenSample);
            treeToken = bitmap("tree-token.png", tokenSample);
            String saved = settings.getString("delivery", "");
            if (saved != null && !saved.isEmpty()) {
                try { game = GameState.deserialize(saved); }
                catch (IllegalArgumentException ex) {
                    Log.e("LanternPost", "Could not read saved delivery", ex);
                    notice = "Your last route couldn't be read. Start a fresh one.";
                }
            }
            setOnApplyWindowInsetsListener((view, insets) -> {
                if (Build.VERSION.SDK_INT >= 30) {
                    android.graphics.Insets safe = insets.getInsets(
                            WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                    insetTop = safe.top;
                    insetBottom = safe.bottom;
                } else {
                    insetTop = insets.getSystemWindowInsetTop();
                    insetBottom = insets.getSystemWindowInsetBottom();
                }
                invalidate();
                return insets;
            });
        }

        private Bitmap bitmap(String name) {
            return bitmap(name, 1);
        }

        private Bitmap bitmap(String name, int sampleSize) {
            try (InputStream stream = getAssets().open(name)) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = sampleSize;
                return BitmapFactory.decodeStream(stream, null, options);
            } catch (IOException e) {
                Log.w("LanternPost", "Missing art: " + name, e);
                return null;
            }
        }

        private void updateVillage() {
            int lights = settings.getInt("lights", 0);
            String desired = lights < 6 ? "village-unlit.png" : lights < 20 ? "village.png" : "village-bright.png";
            if (desired.equals(villageVariant)) return;
            Bitmap next = bitmap(desired);
            villageVariant = desired;
            if (next != null) village = next;
            else if (village == null && !"village.png".equals(desired)) village = bitmap("village.png");
        }

        void save() {
            if (game != null) persist(settings.edit().putString("delivery", game.serialize()));
        }

        private void persist(SharedPreferences.Editor editor) {
            // A completed turn must reach disk before another action or an abrupt process stop.
            if (!editor.commit()) {
                saveFailed = true;
                notice = "Couldn't save your route. Check your device storage.";
                gameHint = notice;
                hintUntil = Long.MAX_VALUE;
                Log.e("LanternPost", "Could not persist the current delivery");
                android.widget.Toast.makeText(MainActivity.this, notice, android.widget.Toast.LENGTH_LONG).show();
                announceForAccessibility(notice);
            } else if (saveFailed) {
                saveFailed = false;
                notice = "";
                hintUntil = 0;
            }
        }

        private void change(Screen next) {
            accessibilityFocus = View.NO_ID;
            hoveredNode = View.NO_ID;
            screen = next;
            setContentDescription(screenDescription());
            if (Build.VERSION.SDK_INT >= 28) setAccessibilityPaneTitle(screenDescription());
            else announceForAccessibility(screenDescription());
            invalidate();
        }

        private String screenDescription() {
            if (screen == Screen.HOME) {
                return "Wick and Way. " + settings.getInt("lights", 0) + " village lights restored. "
                        + (game == null ? "Start a delivery." : game.won || game.lost
                        ? "Your last delivery result is ready." : "A saved delivery is ready to continue.");
            }
            if (screen == Screen.HELP) {
                return "How to play. Move by swiping or tapping a neighboring tile. "
                        + "Tap your own tile to wait. Match each numbered shadow to its marked destination. "
                        + "In later routes, shadow two moves every other action. "
                        + "Use a lantern flare to freeze shadows for three moves; frozen shadows are safe. "
                        + "Collect two letters to unlock the door. Entering it ends the route safely, even if a shadow aims there. "
                        + "A third letter and a flawless delivery earn extra lights.";
            }
            if (screen == Screen.PAUSE) return saveFailed ? "Delivery paused. " + notice
                    : "Delivery paused. Your route has been saved.";
            if (screen == Screen.WIN && game != null) {
                return "Delivered. " + DELIVERY_NOTES[(game.route - 1) % DELIVERY_NOTES.length] + " "
                        + reward() + " village lights restored, " + game.collected + " of 3 letters."
                        + (game.hearts == 3 ? " Flawless delivery, one bonus light." : "")
                        + (saveFailed ? " " + notice : "");
            }
            if (screen == Screen.LOSE) {
                return "Delivery ended. Your village lights are safe. Try again repeats this route; "
                        + "New Route creates another one." + (saveFailed ? " " + notice : "");
            }
            if (screen == Screen.JOURNAL) {
                int deliveries = settings.getInt("deliveries", 0);
                int letters = settings.getInt("keepsakes", 0);
                return "The journal. " + deliveries + " deliveries and " + letters + " letters. "
                        + achievementDescription(deliveries >= 1, "The first light")
                        + achievementDescription(deliveries >= 5, "Familiar footsteps")
                        + achievementDescription(letters >= 10, "Keeper of stories")
                        + achievementDescription(settings.getInt("flawless", 0) >= 3, "Quiet as moonlight")
                        + achievementDescription(deliveries >= 20, "A brighter village");
            }
            if (screen == Screen.SETTINGS) {
                String status = monetization == null ? "" : monetization.getStatus();
                return "Settings. Sound " + (settings.getBoolean("sound", true) ? "on" : "off")
                        + ". Vibration " + (settings.getBoolean("vibration", true) ? "on" : "off")
                        + ". " + (status == null ? "" : status);
            }
            if (screen == Screen.PLAY && game != null) {
                StringBuilder description = new StringBuilder("Delivery ").append(game.route)
                        .append(". ").append(game.hearts).append(" hearts. ")
                        .append(game.collected).append(" of 3 letters. Collect at least 2 before entering the door. ")
                        .append(game.flares).append(" lantern flare. You are at column ")
                        .append(game.playerX + 1).append(", row ").append(game.playerY + 1)
                        .append(". The door is at column ").append(game.exitX + 1)
                        .append(", row ").append(game.exitY + 1).append(". ");
                for (int i = 0; i < game.enemies.size(); i++) {
                    GameState.Enemy enemy = game.enemies.get(i);
                    description.append(enemy.kind == GameState.Enemy.SLOW ? "Slow shadow " : "Shadow ")
                            .append(i + 1).append(" at column ").append(enemy.x + 1)
                            .append(", row ").append(enemy.y + 1);
                    if (enemy.stun > 0) description.append(", frozen for ").append(enemy.stun).append(" moves. ");
                    else description.append(", moving to column ").append(enemy.intentX + 1)
                            .append(", row ").append(enemy.intentY + 1).append(". ");
                }
                for (int y = 0; y < GameState.HEIGHT; y++) for (int x = 0; x < GameState.WIDTH; x++) {
                    if (game.tiles[y][x] == GameState.COLLECTIBLE)
                        description.append("Letter at column ").append(x + 1)
                                .append(", row ").append(y + 1).append(". ");
                }
                return description.toString();
            }
            return "Wick and Way. " + screen.name().toLowerCase(java.util.Locale.ROOT);
        }

        private String achievementDescription(boolean unlocked, String name) {
            return name + (unlocked ? " unlocked. " : " locked. ");
        }

        boolean goBack() {
            switch (screen) {
                case PLAY: change(Screen.PAUSE); return true;
                case PAUSE: change(Screen.PLAY); return true;
                case HELP:
                    settings.edit().putBoolean("tutorial_seen", true).apply();
                    change(helpReturn); return true;
                case SETTINGS: change(settingsReturn); return true;
                case JOURNAL: change(Screen.HOME); return true;
                case WIN:
                case LOSE: change(Screen.HOME); return true;
                default: return false;
            }
        }

        @Override protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawColor(ink);
            float safeHeight = Math.max(1, getHeight() - insetTop - insetBottom);
            scale = Math.min(getWidth() / 360f, safeHeight / 600f);
            contentLeft = (getWidth() - 360f * scale) / 2;
            viewHeight = Math.max(1, (getHeight() - insetTop - insetBottom) / scale);
            canvas.save();
            canvas.translate(contentLeft, insetTop);
            canvas.scale(scale, scale);
            hits.clear();
            background(canvas);
            switch (screen) {
                case HOME: home(canvas); break;
                case PLAY: play(canvas); break;
                case PAUSE: play(canvas); hits.clear(); overlay(canvas); pause(canvas); break;
                case HELP: help(canvas); break;
                case WIN: result(canvas, true); break;
                case LOSE: result(canvas, false); break;
                case JOURNAL: journal(canvas); break;
                case SETTINGS: settings(canvas); break;
            }
            canvas.restore();
            setContentDescription(screenDescription());
        }

        private void background(Canvas c) {
            updateVillage();
            if (village != null) {
                float ratio = Math.max(360f / village.getWidth(), viewHeight / village.getHeight());
                float width = village.getWidth() * ratio, height = village.getHeight() * ratio;
                p.setColor(Color.WHITE);
                p.setAlpha(255);
                c.drawBitmap(village, null, new RectF((360 - width) / 2, (viewHeight - height) / 2,
                        (360 + width) / 2, (viewHeight + height) / 2), p);
            } else c.drawColor(Color.rgb(20, 46, 53));
            p.setShader(new LinearGradient(0, 0, 0, viewHeight,
                    new int[]{0x8A0B2129, 0xAB0D2931, 0xDC0A2027}, null, Shader.TileMode.CLAMP));
            c.drawRect(0, 0, 360, viewHeight, p);
            p.setShader(null);
        }

        private void home(Canvas c) {
            float top = Math.max(28, viewHeight * 0.07f);
            text(c, "WICK &", 180, top + 53, 47, cream, display, Paint.Align.CENTER);
            text(c, "WAY", 180, top + 101, 48, cream, display, Paint.Align.CENTER);
            line(c, 119, top + 119, 241, top + 119, 0xA8F4BE68, 1);
            text(c, "A little light goes a long way.", 180, top + 148, 14, cream, body, Paint.Align.CENTER);

            float buttonY = viewHeight - 167;
            float heroTop = top + 164;
            float heroSize = Math.min(220, Math.max(105, buttonY - heroTop - 52));
            float heroCenter = heroTop + heroSize * 0.54f;
            p.setShader(new android.graphics.RadialGradient(180, heroCenter, heroSize * .55f,
                    new int[]{0x50FFD083, 0x19FFD083, Color.TRANSPARENT}, null, Shader.TileMode.CLAMP));
            c.drawCircle(180, heroCenter, heroSize * .55f, p);
            p.setShader(null);
            if (courier != null) {
                p.setColor(Color.WHITE);
                p.setAlpha(255);
                c.drawBitmap(courier, null, new RectF(180 - heroSize / 2, heroTop,
                        180 + heroSize / 2, heroTop + heroSize), p);
            }
            int lights = settings.getInt("lights", 0);
            text(c, lights == 1 ? "1 village light restored" : lights + " village lights restored",
                    180, buttonY - 27, 13, cream, bold, Paint.Align.CENTER);

            String title = game == null ? "START A DELIVERY"
                    : game.won || game.lost ? "SEE YOUR DELIVERY" : "CONTINUE DELIVERY";
            button(c, 28, buttonY, 304, 54, title, true, () -> {
                if (game == null) newDelivery();
                else if (game.won) change(Screen.WIN);
                else if (game.lost) change(Screen.LOSE);
                else change(Screen.PLAY);
            });
            button(c, 28, buttonY + 67, 146, 46, "JOURNAL", false, () -> change(Screen.JOURNAL));
            button(c, 186, buttonY + 67, 146, 46, "SETTINGS", false, () -> {
                settingsReturn = Screen.HOME;
                change(Screen.SETTINGS);
            });
            if (!notice.isEmpty()) text(c, notice, 180, viewHeight - 16, 10, cream, body, Paint.Align.CENTER);
        }

        private void play(Canvas c) {
            if (game == null) { change(Screen.HOME); return; }
            text(c, "DELIVERY " + game.route, 24, 31, 12, cream, bold, Paint.Align.LEFT);
            text(c, game.collected < 2 ? "Gather 2 lost letters" : "Find the glowing door",
                    24, 55, 18, cream, display, Paint.Align.LEFT);
            circleButton(c, 310, 31, "II", "Pause delivery", () -> change(Screen.PAUSE));
            for (int i = 0; i < 3; i++) heart(c, 31 + i * 22, 89, 7, i < game.hearts ? rose : 0x555D8481);
            text(c, game.collected + " / 3 letters", 335, 94, 12, cream, bold, Paint.Align.RIGHT);
            cell = Math.min(54.5f, Math.max(34, (viewHeight - 220) / GameState.HEIGHT));
            boardX = (360 - cell * GameState.WIDTH) / 2;
            boardY = Math.max(112, (viewHeight - cell * GameState.HEIGHT - 145) / 2);
            board(c);
            float bottom = boardY + cell * GameState.HEIGHT;
            text(c, SystemClock.uptimeMillis() < hintUntil ? gameHint : contextualTip(),
                    180, bottom + 25, 11, cream, body, Paint.Align.CENTER);
            button(c, 24, bottom + 40, 230, 49,
                    game.flares > 0 ? "LANTERN FLARE  ·  1" : "LANTERN FLARE  ·  USED",
                    game.flares > 0, game.flares > 0 ? this::useFlare : null);
            button(c, 265, bottom + 40, 71, 49, "?", false, () -> {
                helpReturn = Screen.PLAY; change(Screen.HELP);
            });
            if (viewHeight >= 680)
                text(c, "Swipe or tap a neighboring tile", 180, bottom + 111, 11, muted, body, Paint.Align.CENTER);
        }

        private void board(Canvas c) {
            float boardWidth = GameState.WIDTH * cell, boardHeight = GameState.HEIGHT * cell;
            round(c, boardX - 5, boardY - 5, boardWidth + 10, boardHeight + 10, 12, 0xD8112D35);
            for (int y = 0; y < GameState.HEIGHT; y++) {
                for (int x = 0; x < GameState.WIDTH; x++) {
                    float left = boardX + x * cell, top = boardY + y * cell;
                    int floor = (x + y) % 2 == 0 ? 0xE52D5359 : 0xE526484F;
                    round(c, left + 1.5f, top + 1.5f, cell - 3, cell - 3, 5, floor);
                    strokeRound(c, left + 2, top + 2, cell - 4, cell - 4, 5, 0x375E9390, .8f);
                    boolean neighboring = Math.abs(x - game.playerX) + Math.abs(y - game.playerY) == 1
                            && game.tiles[y][x] != GameState.WALL;
                    if (neighboring) strokeRound(c, left + 4, top + 4, cell - 8, cell - 8, 4, 0x88EECF93, 1.2f);
                    if (game.tiles[y][x] == GameState.WALL) tree(c, left, top, cell);
                    else if (game.tiles[y][x] == GameState.COLLECTIBLE) envelope(c, left + cell / 2, top + cell / 2, cell * 0.32f);
                    if (x == game.exitX && y == game.exitY) door(c, left, top, cell, game.collected < 2);
                }
            }
            for (GameState.Enemy enemy : game.enemies) {
                if (enemy.stun == 0) {
                    float x = boardX + enemy.intentX * cell, y = boardY + enemy.intentY * cell;
                    round(c, x + 3, y + 3, cell - 6, cell - 6, 5, 0x83E2685D);
                    strokeRound(c, x + 4, y + 4, cell - 8, cell - 8, 5, 0xEFFFF1D5, 1.2f);
                }
            }
            float progress = Math.min(1, (SystemClock.uptimeMillis() - moveStarted) / 150f);
            if (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled()) progress = 1;
            progress = 1 - (1 - progress) * (1 - progress);
            for (int i = 0; i < game.enemies.size(); i++) shadow(c, game.enemies.get(i), i, progress);
            float px = previousX + (game.playerX - previousX) * progress;
            float py = previousY + (game.playerY - previousY) * progress;
            player(c, boardX + px * cell, boardY + py * cell, cell);
            for (int i = 0; i < game.enemies.size(); i++) {
                GameState.Enemy enemy = game.enemies.get(i);
                if (enemy.stun == 0) {
                    float x = boardX + enemy.intentX * cell, y = boardY + enemy.intentY * cell;
                    marker(c, x + cell * (.20f + i * .25f), y + cell * .20f, i + 1, true);
                }
            }
            if (progress < 1 && screen == Screen.PLAY) postInvalidateOnAnimation();
            if (screen == Screen.PLAY) {
                for (int y = 0; y < GameState.HEIGHT; y++) {
                    for (int x = 0; x < GameState.WIDTH; x++) {
                        final int tx = x, ty = y;
                        boolean reachable = Math.abs(x - game.playerX) + Math.abs(y - game.playerY) <= 1
                                && game.tiles[y][x] != GameState.WALL;
                        String label = "Row " + (y + 1) + ", column " + (x + 1);
                        if (x == game.playerX && y == game.playerY) label += ", courier; tap to wait";
                        else if (game.tiles[y][x] == GameState.WALL) label += ", tree";
                        else if (reachable) label += ", tap to move";
                        for (int i = 0; i < game.enemies.size(); i++) {
                            GameState.Enemy e = game.enemies.get(i);
                            if (e.x == x && e.y == y) {
                                label += e.kind == GameState.Enemy.SLOW ? ", slow shadow " : ", shadow ";
                                label += (i + 1) + (e.stun > 0 ? ", frozen for " + e.stun + " moves" : "");
                            }
                            else if (e.stun == 0 && e.intentX == x && e.intentY == y)
                                label += ", shadow " + (i + 1) + " moves here";
                        }
                        if (game.tiles[y][x] == GameState.COLLECTIBLE) label += ", letter";
                        if (game.exitX == x && game.exitY == y)
                            label += game.collected < 2 ? ", door locked until two letters are collected" : ", delivery door";
                        addHit(boardX + x * cell, boardY + y * cell, cell, cell, label,
                                reachable ? () -> move(tx, ty) : null);
                    }
                }
            }
        }

        private void tree(Canvas c, float x, float y, float size) {
            if (treeToken != null) {
                p.setColor(Color.WHITE); p.setAlpha(255);
                c.drawBitmap(treeToken, null, new RectF(x + size * .04f, y + size * .03f,
                        x + size * .96f, y + size * .98f), p);
                return;
            }
            float cx = x + size / 2;
            round(c, cx - size * .06f, y + size * .65f, size * .12f, size * .23f, 2, 0xFF142D32);
            color(0xFF1A3938);
            Path canopy = new Path();
            canopy.moveTo(cx, y + size * .13f);
            canopy.lineTo(x + size * .16f, y + size * .75f);
            canopy.quadTo(cx, y + size * .66f, x + size * .84f, y + size * .75f);
            canopy.close();
            c.drawPath(canopy, p);
            line(c, cx, y + size * .24f, x + size * .32f, y + size * .57f, 0x70557D70, 1);
        }

        private void door(Canvas c, float x, float y, float size, boolean locked) {
            color(locked ? 0x307AA39A : 0x55FFD079);
            c.drawCircle(x + size / 2, y + size / 2, size * .37f, p);
            round(c, x + size * .29f, y + size * .22f, size * .42f, size * .57f, 4,
                    locked ? 0xFF769590 : 0xFFFFD58C);
            round(c, x + size * .35f, y + size * .29f, size * .30f, size * .48f, 3, 0xFF714D37);
            if (locked) {
                strokeRound(c, x + size * .43f, y + size * .42f, size * .14f, size * .14f, 3, cream, 1.5f);
                round(c, x + size * .40f, y + size * .50f, size * .20f, size * .15f, 2, cream);
            } else {
                color(amber); c.drawCircle(x + size * .57f, y + size * .54f, size * .025f, p);
            }
        }

        private void envelope(Canvas c, float x, float y, float size) {
            color(0x40FFC66B); c.drawCircle(x, y, size * .9f, p);
            round(c, x - size * .72f, y - size * .48f, size * 1.44f, size * .96f, 2, 0xFFFFDB9C);
            line(c, x - size * .65f, y - size * .37f, x, y + size * .05f, 0xFF9E7250, 1);
            line(c, x + size * .65f, y - size * .37f, x, y + size * .05f, 0xFF9E7250, 1);
        }

        private void shadow(Canvas c, GameState.Enemy e, int index, float progress) {
            float ex = e.x, ey = e.y;
            if (index < previousShadowX.length
                    && Math.abs(e.x - previousShadowX[index]) + Math.abs(e.y - previousShadowY[index]) <= 1) {
                ex = previousShadowX[index] + (e.x - previousShadowX[index]) * progress;
                ey = previousShadowY[index] + (e.y - previousShadowY[index]) * progress;
            }
            float x = boardX + ex * cell, y = boardY + ey * cell;
            if (shadowToken != null) {
                p.setColor(Color.WHITE); p.setAlpha(255);
                c.drawBitmap(shadowToken, null, new RectF(x + cell * .02f, y + cell * .02f,
                        x + cell * .98f, y + cell * .98f), p);
            } else {
                color(0xFF10232B);
                c.drawOval(x + cell * .20f, y + cell * .20f, x + cell * .80f, y + cell * .83f, p);
                color(e.stun > 0 ? amber : 0xFFF8E6CA);
                c.drawCircle(x + cell * .40f, y + cell * .47f, cell * .045f, p);
                c.drawCircle(x + cell * .60f, y + cell * .47f, cell * .045f, p);
            }
            marker(c, x + cell * .22f, y + cell * .79f, index + 1, false);
            if (e.kind == GameState.Enemy.SLOW) {
                color(0xFFECD39E);
                c.drawCircle(x + cell * .77f, y + cell * .72f, cell * .11f, p);
                line(c, x + cell * .77f, y + cell * .72f, x + cell * .77f, y + cell * .65f, ink, 1);
                line(c, x + cell * .77f, y + cell * .72f, x + cell * .82f, y + cell * .75f, ink, 1);
            }
            if (e.stun > 0) {
                text(c, "Z" + e.stun, x + cell * .73f, y + cell * .29f, cell * .18f, amber, bold, Paint.Align.CENTER);
            }
        }

        private void marker(Canvas c, float x, float y, int number, boolean destination) {
            color(destination ? 0xFFF3D6AA : 0xFF16313B);
            c.drawCircle(x, y, cell * .145f, p);
            text(c, String.valueOf(number), x, y + cell * .075f, cell * .20f,
                    destination ? ink : cream, bold, Paint.Align.CENTER);
        }

        private void player(Canvas c, float x, float y, float size) {
            Bitmap sprite = courierToken != null ? courierToken : courier;
            if (sprite != null) {
                p.setColor(Color.WHITE); p.setAlpha(255);
                c.drawBitmap(sprite, null, new RectF(x - size * .10f, y - size * .15f,
                        x + size * 1.10f, y + size * 1.08f), p);
            } else {
                color(0xFF83BBA7); c.drawCircle(x + size / 2, y + size * .48f, size * .28f, p);
                color(amber); c.drawCircle(x + size * .68f, y + size * .63f, size * .12f, p);
            }
        }

        private void pause(Canvas c) {
            float y = Math.max(75, viewHeight / 2 - 165);
            panel(c, 23, y, 314, 322);
            text(c, "Take your time.", 180, y + 53, 29, cream, display, Paint.Align.CENTER);
            text(c, "The village can wait.", 180, y + 79, 13, muted, body, Paint.Align.CENTER);
            button(c, 45, y + 105, 270, 52, "KEEP GOING", true, () -> change(Screen.PLAY));
            button(c, 45, y + 169, 270, 45, "HOW TO PLAY", false, () -> {
                helpReturn = Screen.PAUSE; change(Screen.HELP);
            });
            button(c, 45, y + 226, 270, 45, "RETURN TO VILLAGE", false, () -> { save(); change(Screen.HOME); });
            if (saveFailed) text(c, "Your route could not be saved.", 180, y + 298, 11, rose, bold, Paint.Align.CENTER);
        }

        private void help(Canvas c) {
            float y = Math.max(18, (viewHeight - 590) / 2);
            text(c, "A little night route", 28, y + 43, 29, cream, display, Paint.Align.LEFT);
            text(c, "A delivery takes just a few moments.", 28, y + 70, 13, muted, body, Paint.Align.LEFT);
            helpRow(c, y + 105, "1", "MOVE", "Swipe, or tap a tile next to you.", "Tap your own tile to wait.");
            helpRow(c, y + 196, "2", "READ THE SHADOWS", "Match each number to its red tile.",
                    game != null && game.route >= 5 ? "Shadow 2 moves every other turn." : "That's where the shadow moves next.");
            helpRow(c, y + 287, "3", "CARRY THE LIGHT", "Your flare freezes shadows for", "three moves. Frozen shadows are safe.");
            helpRow(c, y + 378, "4", "DELIVER", "Collect 2 letters, then reach the door.", "The open door ends the route safely.");
            button(c, 28, Math.min(viewHeight - 72, y + 493), 304, 52, "GOT IT", true, () -> {
                settings.edit().putBoolean("tutorial_seen", true).apply();
                change(helpReturn);
            });
        }

        private void helpRow(Canvas c, float y, String number, String title, String one, String two) {
            round(c, 28, y, 37, 37, 10, 0xFF395E5B);
            text(c, number, 46.5f, y + 25, 15, cream, bold, Paint.Align.CENTER);
            text(c, title, 79, y + 13, 11, amber, bold, Paint.Align.LEFT);
            text(c, one, 79, y + 36, 13, cream, body, Paint.Align.LEFT);
            text(c, two, 79, y + 55, 13, muted, body, Paint.Align.LEFT);
        }

        private void result(Canvas c, boolean won) {
            float y = Math.max(38, viewHeight * .12f);
            text(c, won ? "Delivered." : "A small detour.", 180, y + 42, 35, cream, display, Paint.Align.CENTER);
            String message = won ? DELIVERY_NOTES[(game.route - 1) % DELIVERY_NOTES.length]
                    : "Even the best couriers get turned around.";
            text(c, message,
                    180, y + 70, 13, muted, body, Paint.Align.CENTER);
            if (won) {
                color(0x35FFC66B); c.drawCircle(180, y + 163, 67, p);
                envelope(c, 180, y + 159, 38);
                text(c, "+" + reward(), 180, y + 250, 36, amber, display, Paint.Align.CENTER);
                text(c, "VILLAGE LIGHTS", 180, y + 273, 11, cream, bold, Paint.Align.CENTER);
                text(c, game.collected + " of 3 letters" + (game.hearts == 3 ? "  ·  flawless +1" : ""),
                        180, y + 303, 13, muted, body, Paint.Align.CENTER);
            } else {
                color(0x354F8A80); c.drawCircle(180, y + 163, 67, p);
                heart(c, 180, y + 165, 30, rose);
                text(c, "Your village lights are safe.", 180, y + 260, 15, cream, body, Paint.Align.CENTER);
                text(c, "Try a new route whenever you're ready.", 180, y + 286, 12, muted, body, Paint.Align.CENTER);
            }
            float bottom = viewHeight - 145;
            if (saveFailed) wrappedText(c, notice, 28, bottom - 38, 304, 12, rose);
            button(c, 28, bottom, 304, 53, won ? "NEXT DELIVERY" : "TRY AGAIN", true, () -> {
                if (transitioning) return;
                if (won && monetization != null) {
                    transitioning = true;
                    monetization.maybeShowInterstitial(settings.getInt("deliveries", 0), () -> {
                        transitioning = false; newDelivery();
                    });
                } else if (won) newDelivery();
                else startDelivery(game.route, game.seed);
            });
            if (won) {
                button(c, 28, bottom + 65, 304, 45, "RETURN TO VILLAGE", false, () -> change(Screen.HOME));
            } else {
                button(c, 28, bottom + 65, 146, 45, "NEW ROUTE", false, this::newDelivery);
                button(c, 186, bottom + 65, 146, 45, "VILLAGE", false, () -> change(Screen.HOME));
            }
        }

        private void journal(Canvas c) {
            header(c, "The journal", () -> change(Screen.HOME));
            int deliveries = settings.getInt("deliveries", 0), keepsakes = settings.getInt("keepsakes", 0);
            text(c, "A record of the light you've carried.", 28, 92, 13, muted, body, Paint.Align.LEFT);
            float y = 134;
            achievement(c, y, deliveries >= 1, "The first light", "Complete your first delivery");
            achievement(c, y + 80, deliveries >= 5, "Familiar footsteps", "Complete 5 deliveries");
            achievement(c, y + 160, keepsakes >= 10, "Keeper of stories", "Find 10 letters");
            achievement(c, y + 240, settings.getInt("flawless", 0) >= 3, "Quiet as moonlight", "Finish 3 deliveries with every heart");
            achievement(c, y + 320, deliveries >= 20, "A brighter village", "Complete 20 deliveries");
            text(c, deliveries + " deliveries   ·   " + keepsakes + " letters", 180,
                    Math.min(viewHeight - 35, y + 430), 12, cream, bold, Paint.Align.CENTER);
        }

        private void achievement(Canvas c, float y, boolean unlocked, String title, String description) {
            color(unlocked ? 0x5548A38E : 0x443F6161); c.drawCircle(49, y + 21, 20, p);
            if (unlocked) {
                line(c, 41, y + 21, 47, y + 27, amber, 2);
                line(c, 47, y + 27, 58, y + 15, amber, 2);
            } else {
                color(0xFF91AAA1); c.drawCircle(49, y + 21, 3, p);
            }
            text(c, title, 82, y + 18, 16, cream, display, Paint.Align.LEFT);
            text(c, description, 82, y + 39, 12, muted, body, Paint.Align.LEFT);
            line(c, 82, y + 59, 331, y + 59, 0x335C8580, 1);
        }

        private void settings(Canvas c) {
            header(c, "Settings", () -> change(settingsReturn));
            float y = 105;
            settingRow(c, y, "Sound", settings.getBoolean("sound", true) ? "ON" : "OFF", () -> {
                settings.edit().putBoolean("sound", !settings.getBoolean("sound", true)).apply(); invalidate();
            });
            settingRow(c, y + 70, "Vibration", settings.getBoolean("vibration", true) ? "ON" : "OFF", () -> {
                settings.edit().putBoolean("vibration", !settings.getBoolean("vibration", true)).apply(); invalidate();
            });
            text(c, "SUPPORT THE VILLAGE", 28, y + 180, 11, amber, bold, Paint.Align.LEFT);
            String price = monetization == null ? "" : monetization.getPriceText();
            boolean owned = monetization != null && monetization.isAdFree();
            button(c, 28, y + 199, 304, 50,
                    owned ? "ADS REMOVED" : price == null || price.isEmpty() ? "REMOVE ADS" : "REMOVE ADS  ·  " + price,
                    !owned, owned ? null : () -> { if (monetization != null) monetization.buyRemoveAds(); });
            text(c, "A one-time purchase. Yours to keep.", 28, y + 271, 12, muted, body, Paint.Align.LEFT);
            button(c, 28, y + 290, 304, 45, "RESTORE PURCHASES", false,
                    () -> { if (monetization != null) monetization.restorePurchases(); });
            if (monetization != null && monetization.privacyOptionsRequired())
                button(c, 28, y + 346, 304, 45, "PRIVACY OPTIONS", false, () -> monetization.showPrivacyOptions());
            String status = monetization == null ? "" : monetization.getStatus();
            if (status != null && !status.isEmpty()) {
                wrappedText(c, status, 28, y + 417, 304, 11, cream);
            }
            text(c, "CREDITS & LICENSES", 180, viewHeight - 22, 10, muted, bold, Paint.Align.CENTER);
            addHit(80, viewHeight - 55, 200, 48, "Credits and licenses", this::showCredits);
        }

        private void showCredits() {
            String license;
            try (InputStream input = getAssets().open("fraunces-license.txt");
                 java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream()) {
                byte[] buffer = new byte[1024];
                int count;
                while ((count = input.read(buffer)) != -1) bytes.write(buffer, 0, count);
                license = bytes.toString("UTF-8");
            } catch (IOException error) {
                Log.e("LanternPost", "Could not read bundled font license", error);
                license = "The bundled font license could not be read.";
            }
            new android.app.AlertDialog.Builder(MainActivity.this)
                    .setTitle("Credits & licenses")
                    .setMessage("Original artwork was created for Wick & Way using image generation.\n\n"
                            + "Fraunces typeface license:\n\n" + license)
                    .setPositiveButton("Close", null).show();
        }

        private void settingRow(Canvas c, float y, String title, String value, Runnable action) {
            text(c, title, 28, y + 28, 16, cream, body, Paint.Align.LEFT);
            text(c, value, 327, y + 28, 12, amber, bold, Paint.Align.RIGHT);
            line(c, 28, y + 48, 332, y + 48, 0x445C8580, 1);
            addHit(20, y - 2, 320, 53, title + ", " + value, action);
        }

        private void header(Canvas c, String title, Runnable back) {
            circleButton(c, 43, 36, "‹", "Go back", back);
            text(c, title, 79, 45, 27, cream, display, Paint.Align.LEFT);
        }

        private void newDelivery() {
            int route = Math.max(1, settings.getInt("next_route", 1));
            startDelivery(route, random.nextLong());
        }

        private void startDelivery(int route, long seed) {
            game = GameState.newRoute(route, seed);
            previousX = game.playerX; previousY = game.playerY;
            for (int i = 0; i < game.enemies.size(); i++) {
                previousShadowX[i] = game.enemies.get(i).x;
                previousShadowY[i] = game.enemies.get(i).y;
            }
            moveStarted = 0;
            save();
            change(Screen.PLAY);
        }

        private String contextualTip() {
            if (game.collected >= 2) {
                for (GameState.Enemy enemy : game.enemies) {
                    if (enemy.stun == 0 && enemy.intentX == game.exitX && enemy.intentY == game.exitY)
                        return "The open door is safe, even if marked";
                }
            }
            if (game.route >= 5 && game.turns < 7 && game.enemies.size() > 1) {
                GameState.Enemy slow = game.enemies.get(1);
                if (slow.kind == GameState.Enemy.SLOW) {
                    if (slow.stun > 0) return "Shadow 2 is sleeping for " + slow.stun + " moves";
                    return "Shadow 2 moves every other turn";
                }
            }
            if (settings.getBoolean("tutorial_seen", false)) return "Match numbers to each shadow's next tile";
            if (game.turns == 0) return "Swipe or tap a neighboring tile to move";
            if (game.flares > 0) {
                for (GameState.Enemy enemy : game.enemies) {
                    if (Math.abs(enemy.x - game.playerX) + Math.abs(enemy.y - game.playerY) <= 2)
                        return "Use your flare to freeze nearby shadows";
                }
            }
            if (game.collected == 0 && game.turns <= 2) return "Match each shadow to its numbered tile";
            if (game.collected == 1) return "One letter found. Two open the door";
            if (game.collected >= 2) return "The door is open. Deliver when you're ready";
            return "Collect two letters to unlock the door";
        }

        private void move(int x, int y) {
            if (screen != Screen.PLAY || game == null) return;
            if (x == game.exitX && y == game.exitY && game.collected < 2
                    && Math.abs(x - game.playerX) + Math.abs(y - game.playerY) <= 1) {
                gameHint = "Find two letters to open the door";
                hintUntil = SystemClock.uptimeMillis() + 2600;
                announceForAccessibility(gameHint);
                invalidate();
                postInvalidateDelayed(2600);
                return;
            }
            int beforeHearts = game.hearts, beforeKeepsakes = game.collected;
            int x0 = game.playerX, y0 = game.playerY;
            for (int i = 0; i < game.enemies.size(); i++) {
                previousShadowX[i] = game.enemies.get(i).x;
                previousShadowY[i] = game.enemies.get(i).y;
            }
            if (!game.move(x, y)) return;
            previousX = x0; previousY = y0; moveStarted = SystemClock.uptimeMillis();
            if (game.hearts < beforeHearts) {
                sound(hurtSound); vibrate(true);
            } else if (game.collected > beforeKeepsakes) sound(collectSound);
            else sound(stepSound);
            if (game.won) {
                int deliveries = settings.getInt("deliveries", 0) + 1;
                persist(settings.edit().putString("delivery", game.serialize())
                        .putInt("deliveries", deliveries)
                        .putInt("lights", settings.getInt("lights", 0) + reward())
                        .putInt("keepsakes", settings.getInt("keepsakes", 0) + game.collected)
                        .putInt("flawless", settings.getInt("flawless", 0) + (game.hearts == 3 ? 1 : 0))
                        .putBoolean("tutorial_seen", true)
                        .putInt("next_route", game.route + 1));
                sound(successSound);
                change(Screen.WIN);
            } else if (game.lost) {
                save(); change(Screen.LOSE);
            } else { save(); invalidate(); }
            if (!game.won && !game.lost) {
                String announcement;
                if (game.hearts < beforeHearts) announcement = "Hit. " + game.hearts + " hearts left.";
                else if (game.collected > beforeKeepsakes)
                    announcement = "Letter collected. " + game.collected + " of 3.";
                else if (x == x0 && y == y0) announcement = "Waited one turn.";
                else announcement = "Moved " + (x < x0 ? "left" : x > x0 ? "right" : y < y0 ? "up" : "down") + ".";
                for (GameState.Enemy enemy : game.enemies) {
                    if (enemy.stun == 0 && enemy.intentX == game.playerX && enemy.intentY == game.playerY) {
                        announcement += " A shadow is moving to your tile.";
                        break;
                    }
                }
                announceForAccessibility(announcement);
            }
        }

        private int reward() {
            return 1 + game.collected + (game.hearts == 3 ? 1 : 0);
        }

        private void useFlare() {
            if (screen == Screen.PLAY && game != null && game.flare()) {
                sound(flareSound); vibrate(false); save(); invalidate();
                announceForAccessibility("Shadows frozen for three moves.");
            }
        }

        private void vibrate(boolean warning) {
            if (!settings.getBoolean("vibration", true)) return;
            int feedback = Build.VERSION.SDK_INT >= 30
                    ? (warning ? HapticFeedbackConstants.REJECT : HapticFeedbackConstants.CONFIRM)
                    : (warning ? HapticFeedbackConstants.LONG_PRESS : HapticFeedbackConstants.KEYBOARD_TAP);
            performHapticFeedback(feedback);
        }

        private void overlay(Canvas c) { color(0xB8091A20); c.drawRect(0, 0, 360, viewHeight, p); }
        private void panel(Canvas c, float x, float y, float w, float h) {
            round(c, x, y + 4, w, h, 18, 0x55000000);
            round(c, x, y, w, h, 18, 0xFF193940);
        }

        private void button(Canvas c, float x, float y, float w, float h, String label, boolean primary, Runnable action) {
            round(c, x, y + 3, w, h, 12, 0x55000000);
            round(c, x, y, w, h, 12, primary ? amber : 0xFF315359);
            text(c, label, x + w / 2, y + h / 2 + 4, 11.5f,
                    primary ? ink : cream, bold, Paint.Align.CENTER);
            if (action != null) addHit(x, y, w, h, label, action);
        }

        private void circleButton(Canvas c, float x, float y, String glyph, String description, Runnable action) {
            color(0xC6385B5C); c.drawCircle(x, y, 23, p);
            text(c, glyph, x, y + (glyph.equals("‹") ? 7 : 4), glyph.equals("‹") ? 25 : 12, cream, bold, Paint.Align.CENTER);
            addHit(x - 24, y - 24, 48, 48, description, action);
        }

        private void addHit(float x, float y, float w, float h, String label, Runnable action) {
            hits.add(new Hit(new RectF(x, y, x + w, y + h), label, action));
        }

        private void color(int color) { p.reset(); p.setAntiAlias(true); p.setFilterBitmap(true); p.setColor(color); }
        private void round(Canvas c, float x, float y, float w, float h, float radius, int color) {
            color(color); c.drawRoundRect(x, y, x + w, y + h, radius, radius, p);
        }
        private void strokeRound(Canvas c, float x, float y, float w, float h, float radius, int color, float width) {
            color(color); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(width);
            c.drawRoundRect(x, y, x + w, y + h, radius, radius, p); p.setStyle(Paint.Style.FILL);
        }
        private void line(Canvas c, float x1, float y1, float x2, float y2, int color, float width) {
            color(color); p.setStrokeWidth(width); p.setStrokeCap(Paint.Cap.ROUND); c.drawLine(x1, y1, x2, y2, p);
        }
        private void text(Canvas c, String value, float x, float y, float size, int color, Typeface font, Paint.Align align) {
            color(color); p.setTypeface(font); p.setTextAlign(align);
            float actualSize = font != display && size >= 10 ? size * textScale : size;
            p.setTextSize(actualSize);
            float available = align == Paint.Align.CENTER ? Math.min(x, 360 - x) * 2 - 12
                    : align == Paint.Align.RIGHT ? x - 12 : 348 - x;
            if (available > 0 && p.measureText(value) > available)
                p.setTextSize(actualSize * available / p.measureText(value));
            c.drawText(value, x, y, p);
        }
        private void wrappedText(Canvas c, String value, float x, float y, float width, float size, int textColor) {
            size *= textScale;
            color(textColor); p.setTypeface(body); p.setTextAlign(Paint.Align.LEFT); p.setTextSize(size);
            StringBuilder row = new StringBuilder();
            for (String word : value.split(" ")) {
                String candidate = row.length() == 0 ? word : row + " " + word;
                if (row.length() > 0 && p.measureText(candidate) > width) {
                    c.drawText(row.toString(), x, y, p);
                    y += size * 1.4f;
                    row.setLength(0);
                }
                if (row.length() > 0) row.append(' ');
                row.append(word);
            }
            if (row.length() > 0) c.drawText(row.toString(), x, y, p);
        }
        private void heart(Canvas c, float x, float y, float size, int color) {
            color(color);
            Path path = new Path();
            path.moveTo(x, y + size);
            path.cubicTo(x - size * 1.6f, y + size * .1f, x - size, y - size, x, y - size * .35f);
            path.cubicTo(x + size, y - size, x + size * 1.6f, y + size * .1f, x, y + size);
            path.close(); c.drawPath(path, p);
        }

        @Override public boolean onTouchEvent(MotionEvent event) {
            float x = (event.getX() - contentLeft) / scale, y = (event.getY() - insetTop) / scale;
            if (event.getActionMasked() == MotionEvent.ACTION_DOWN) {
                downX = x;
                downY = y;
                pressedScreen = screen;
                pressedHit = null;
                for (int i = hits.size() - 1; i >= 0; i--) {
                    if (hits.get(i).bounds.contains(x, y)) { pressedHit = hits.get(i); break; }
                }
                boolean onBoard = x >= boardX && x < boardX + cell * GameState.WIDTH
                        && y >= boardY && y < boardY + cell * GameState.HEIGHT;
                pressedControl = screen == Screen.PLAY && pressedHit != null && !onBoard;
                return true;
            }
            if (event.getActionMasked() == MotionEvent.ACTION_UP) {
                float dx = x - downX, dy = y - downY;
                if (screen != pressedScreen) { pressedHit = null; return true; }
                if (screen == Screen.PLAY && game != null && !pressedControl
                        && Math.max(Math.abs(dx), Math.abs(dy)) > 24) {
                    if (Math.abs(dx) > Math.abs(dy)) move(game.playerX + (dx > 0 ? 1 : -1), game.playerY);
                    else move(game.playerX, game.playerY + (dy > 0 ? 1 : -1));
                } else if (Math.max(Math.abs(dx), Math.abs(dy)) <= 24
                        && pressedHit != null && pressedHit.bounds.contains(x, y) && pressedHit.action != null) {
                    performClick();
                    pressedHit.action.run();
                }
                pressedHit = null;
                return true;
            }
            if (event.getActionMasked() == MotionEvent.ACTION_CANCEL) pressedHit = null;
            return true;
        }

        @Override public boolean performClick() { super.performClick(); return true; }

        @Override public boolean dispatchHoverEvent(MotionEvent event) {
            AccessibilityManager manager = (AccessibilityManager) getSystemService(Context.ACCESSIBILITY_SERVICE);
            if (manager == null || !manager.isEnabled() || !manager.isTouchExplorationEnabled())
                return super.dispatchHoverEvent(event);
            int next = View.NO_ID;
            if (event.getActionMasked() != MotionEvent.ACTION_HOVER_EXIT) {
                float x = (event.getX() - contentLeft) / scale, y = (event.getY() - insetTop) / scale;
                for (int i = hits.size() - 1; i >= 0; i--) {
                    if (hits.get(i).bounds.contains(x, y)) { next = i + 1; break; }
                }
            }
            if (next != hoveredNode) {
                if (hoveredNode != View.NO_ID) accessibilityEvent(hoveredNode, AccessibilityEvent.TYPE_VIEW_HOVER_EXIT);
                hoveredNode = next;
                if (next != View.NO_ID) accessibilityEvent(next, AccessibilityEvent.TYPE_VIEW_HOVER_ENTER);
            }
            return true;
        }

        private void accessibilityEvent(int id, int type) {
            if (id < 1 || id > hits.size() || getParent() == null) return;
            AccessibilityEvent event = AccessibilityEvent.obtain(type);
            event.setPackageName(getPackageName());
            event.setClassName("android.widget.Button");
            event.setContentDescription(hits.get(id - 1).label);
            event.setSource(this, id);
            getParent().requestSendAccessibilityEvent(this, event);
        }
        @Override public boolean onKeyDown(int keyCode, KeyEvent event) {
            if (screen == Screen.PLAY && game != null) {
                if (keyCode == KeyEvent.KEYCODE_DPAD_UP) { move(game.playerX, game.playerY - 1); return true; }
                if (keyCode == KeyEvent.KEYCODE_DPAD_DOWN) { move(game.playerX, game.playerY + 1); return true; }
                if (keyCode == KeyEvent.KEYCODE_DPAD_LEFT) { move(game.playerX - 1, game.playerY); return true; }
                if (keyCode == KeyEvent.KEYCODE_DPAD_RIGHT) { move(game.playerX + 1, game.playerY); return true; }
            }
            return super.onKeyDown(keyCode, event);
        }

        @Override public AccessibilityNodeProvider getAccessibilityNodeProvider() { return accessibility; }

        private final class GameAccessibility extends AccessibilityNodeProvider {
            @Override public AccessibilityNodeInfo createAccessibilityNodeInfo(int virtualViewId) {
                if (virtualViewId == View.NO_ID) {
                    AccessibilityNodeInfo info = AccessibilityNodeInfo.obtain(GameView.this);
                    onInitializeAccessibilityNodeInfo(info);
                    for (int i = 0; i < hits.size(); i++) info.addChild(GameView.this, i + 1);
                    return info;
                }
                int i = virtualViewId - 1;
                if (i < 0 || i >= hits.size()) return null;
                Hit hit = hits.get(i);
                AccessibilityNodeInfo info = AccessibilityNodeInfo.obtain();
                info.setPackageName(getPackageName());
                info.setClassName("android.widget.Button");
                info.setSource(GameView.this, virtualViewId);
                info.setParent(GameView.this);
                info.setContentDescription(hit.label);
                info.setEnabled(true); info.setClickable(hit.action != null); info.setVisibleToUser(true);
                info.setFocusable(true);
                info.setAccessibilityFocused(accessibilityFocus == virtualViewId);
                if (hit.action != null) info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                info.addAction(accessibilityFocus == virtualViewId
                        ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CLEAR_ACCESSIBILITY_FOCUS
                        : AccessibilityNodeInfo.AccessibilityAction.ACTION_ACCESSIBILITY_FOCUS);
                Rect bounds = new Rect(Math.round(hit.bounds.left * scale + contentLeft), Math.round(hit.bounds.top * scale + insetTop),
                        Math.round(hit.bounds.right * scale + contentLeft), Math.round(hit.bounds.bottom * scale + insetTop));
                info.setBoundsInParent(bounds);
                int[] position = new int[2]; getLocationOnScreen(position); bounds.offset(position[0], position[1]);
                info.setBoundsInScreen(bounds);
                return info;
            }
            @Override public boolean performAction(int virtualViewId, int action, Bundle arguments) {
                int i = virtualViewId - 1;
                if (action == AccessibilityNodeInfo.ACTION_CLICK && i >= 0 && i < hits.size()
                        && hits.get(i).action != null) {
                    hits.get(i).action.run(); return true;
                }
                if (i >= 0 && i < hits.size() && action == AccessibilityNodeInfo.ACTION_ACCESSIBILITY_FOCUS) {
                    if (accessibilityFocus != View.NO_ID)
                        accessibilityEvent(accessibilityFocus, AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUS_CLEARED);
                    accessibilityFocus = virtualViewId;
                    accessibilityEvent(virtualViewId, AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUSED);
                    return true;
                }
                if (action == AccessibilityNodeInfo.ACTION_CLEAR_ACCESSIBILITY_FOCUS && accessibilityFocus == virtualViewId) {
                    accessibilityFocus = View.NO_ID;
                    accessibilityEvent(virtualViewId, AccessibilityEvent.TYPE_VIEW_ACCESSIBILITY_FOCUS_CLEARED);
                    return true;
                }
                return super.performAction(virtualViewId, action, arguments);
            }
        }
    }

    private static final class Hit {
        final RectF bounds;
        final String label;
        final Runnable action;
        Hit(RectF bounds, String label, Runnable action) {
            this.bounds = bounds; this.label = label; this.action = action;
        }
    }
}
