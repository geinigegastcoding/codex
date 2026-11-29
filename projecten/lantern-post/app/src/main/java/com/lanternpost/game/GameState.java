package com.lanternpost.game;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Platform-independent state and rules for one Lantern Post route. */
public final class GameState {
    public static final int WIDTH = 6;
    public static final int HEIGHT = 7;
    public static final int FLOOR = 0;
    public static final int WALL = 1;
    public static final int COLLECTIBLE = 2;

    private static final int SAVE_VERSION = 2;
    private static final int START_X = 0;
    private static final int START_Y = HEIGHT - 1;
    private static final int HEARTS = 3;
    public static final int LETTERS_REQUIRED = 2;
    public static final int LETTERS_TOTAL = 3;
    private static final int FLARE_STUN_MOVES = 3;
    private static final int[] DX = {1, -1, 0, 0};
    private static final int[] DY = {0, 0, 1, -1};

    public int route;
    public long seed;
    public int playerX;
    public int playerY;
    public int exitX;
    public int exitY;
    public int hearts;
    public int flares;
    public int turns;
    public int collected;
    public boolean won;
    public boolean lost;
    /** Indexed as tiles[y][x]. */
    public int[][] tiles;
    public List<Enemy> enemies;

    public static final class Enemy {
        public static final int CHASER = 0;
        public static final int SLOW = 1;
        /** Behavior used by the UI to distinguish the shadow's timing rule. */
        public int kind = CHASER;
        public int x;
        public int y;
        public int intentX;
        public int intentY;
        /** Number of future player moves for which this shadow remains stunned. */
        public int stun;

        private Enemy(int x, int y) {
            this.x = x;
            this.y = y;
            this.intentX = x;
            this.intentY = y;
        }
    }

    private GameState() { }

    public static GameState newRoute(int route, long seed) {
        if (route < 1) throw new IllegalArgumentException("route must be positive");
        GameState s = new GameState();
        s.route = route;
        s.seed = seed;
        s.playerX = START_X;
        s.playerY = START_Y;
        s.exitX = WIDTH - 1;
        s.exitY = 0;
        s.hearts = HEARTS;
        s.flares = 1;
        s.tiles = new int[HEIGHT][WIDTH];
        s.enemies = new ArrayList<>();
        Random random = new Random(mixSeed(seed, route));

        ArrayList<int[]> mainPath = randomizedMonotonicPath(random);
        ArrayList<int[]> firstAlternative = monotonicPath(false);
        ArrayList<int[]> secondAlternative = monotonicPath(true);
        ArrayList<int[]> alternative = distinctPathTiles(mainPath, firstAlternative)
                >= distinctPathTiles(mainPath, secondAlternative) ? firstAlternative : secondAlternative;
        if (distinctPathTiles(mainPath, alternative) < 2) {
            alternative = alternative == firstAlternative ? secondAlternative : firstAlternative;
        }

        // Scatter walls first, then carve two guaranteed connected routes with a shared finish.
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                if (random.nextDouble() < Math.min(0.18 + route * 0.01, 0.34)) {
                    s.tiles[y][x] = WALL;
                }
            }
        }
        carve(s.tiles, mainPath);
        carve(s.tiles, alternative);

        placeLetters(s.tiles, random);

        int enemyCount = route >= 5 ? 2 : 1;
        ArrayList<int[]> spawnCandidates = s.reachableFrom(s.exitX, s.exitY);
        spawnCandidates.removeIf(p -> manhattan(p[0], p[1], START_X, START_Y) < 4
                || (p[0] == s.exitX && p[1] == s.exitY));
        for (int i = spawnCandidates.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int[] tmp = spawnCandidates.get(i);
            spawnCandidates.set(i, spawnCandidates.get(j));
            spawnCandidates.set(j, tmp);
        }
        for (int i = 0; i < enemyCount; i++) {
            int[] p = spawnCandidates.get(i);
            Enemy enemy = new Enemy(p[0], p[1]);
            if (route >= 5 && i == 1) enemy.kind = Enemy.SLOW;
            if (route >= 5 && route <= 7 && enemy.kind == Enemy.SLOW) enemy.stun = FLARE_STUN_MOVES;
            s.enemies.add(enemy);
        }
        s.refreshIntents();
        return s;
    }

    /** Attempts one orthogonal step, or waits when selecting the player's current cell. */
    public boolean move(int x, int y) {
        if (won || lost || !inside(x, y) || tiles[y][x] == WALL
                || manhattan(playerX, playerY, x, y) > 1
                || (x == exitX && y == exitY && collected < LETTERS_REQUIRED)) return false;

        playerX = x;
        playerY = y;
        turns++;
        if (tiles[y][x] == COLLECTIBLE) {
            collected++;
            tiles[y][x] = FLOOR;
        }

        if (playerX == exitX && playerY == exitY) {
            won = true;
            for (Enemy enemy : enemies) {
                if (enemy.x == playerX && enemy.y == playerY) relocateWithoutDamage(enemy);
            }
            clearIntents();
            return true;
        }

        // Entering a shadow's current tile is a contact even if it was about to move away.
        ArrayList<Enemy> hitBeforeEnemyPhase = new ArrayList<>();
        for (Enemy enemy : enemies) {
            if (enemy.x == playerX && enemy.y == playerY) {
                if (enemy.stun == 0) {
                    hitAndRelocate(enemy);
                    hitBeforeEnemyPhase.add(enemy);
                } else {
                    relocateWithoutDamage(enemy);
                }
            }
        }
        if (lost) {
            clearIntents();
            return true;
        }
        resolveEnemyTurn(hitBeforeEnemyPhase);
        if (lost) clearIntents();
        else refreshIntents();
        return true;
    }

    /** Uses the route's single flare; it costs a turn and the activation itself is safe. */
    public boolean flare() {
        if (won || lost || flares <= 0) return false;
        flares--;
        turns++;
        for (Enemy enemy : enemies) enemy.stun = FLARE_STUN_MOVES;
        // No enemy movement on activation. The three protected moves begin after this turn.
        refreshIntents();
        return true;
    }

    private void resolveEnemyTurn(List<Enemy> hitBeforeEnemyPhase) {
        for (Enemy enemy : enemies) {
            if (enemy.stun > 0) {
                if (!hitBeforeEnemyPhase.contains(enemy)) enemy.stun--;
                continue;
            }
            // The intent shown before the player's action already accounts for this beat.
            if (enemy.kind == Enemy.SLOW && (turns & 1) != 0) continue;
            // The intent was declared before the player's action. Honor it exactly.
            int nx = enemy.intentX;
            int ny = enemy.intentY;
            if (nx == playerX && ny == playerY) {
                hitAndRelocate(enemy);
            } else if (inside(nx, ny) && tiles[ny][nx] != WALL && !occupiedByOther(enemy, nx, ny)) {
                enemy.x = nx;
                enemy.y = ny;
            }
            if (lost) return;
        }
    }

    private void hitAndRelocate(Enemy enemy) {
        hearts = Math.max(0, hearts - 1);
        if (hearts == 0) lost = true;
        enemy.stun = 2;
        relocateWithoutDamage(enemy);
    }

    private void relocateWithoutDamage(Enemy enemy) {
        int[] safe = nearestSafeFloor(enemy);
        enemy.x = safe[0];
        enemy.y = safe[1];
        enemy.intentX = enemy.x;
        enemy.intentY = enemy.y;
    }

    private int[] nearestSafeFloor(Enemy moving) {
        for (int distance = 0; distance < WIDTH + HEIGHT; distance++) {
            for (int y = 0; y < HEIGHT; y++) for (int x = 0; x < WIDTH; x++) {
                if (manhattan(x, y, playerX, playerY) != distance || (x == playerX && y == playerY)
                        || tiles[y][x] == WALL
                        || occupiedByOther(moving, x, y) || reservedByOtherIntent(moving, x, y)
                        || (x == moving.x && y == moving.y) || (x == exitX && y == exitY)) continue;
                return new int[]{x, y};
            }
        }
        // A valid generated map always has spare floor cells; this is a defensive fallback.
        return new int[]{moving.x, moving.y};
    }

    private boolean occupiedByOther(Enemy moving, int x, int y) {
        for (Enemy e : enemies) if (e != moving && e.x == x && e.y == y) return true;
        return false;
    }

    private boolean reservedByOtherIntent(Enemy moving, int x, int y) {
        for (Enemy e : enemies) {
            if (e != moving && e.stun == 0 && e.intentX == x && e.intentY == y) return true;
        }
        return false;
    }

    private void refreshIntents() {
        boolean[][] reserved = new boolean[HEIGHT][WIDTH];
        for (Enemy e : enemies) reserved[e.y][e.x] = true;
        for (Enemy e : enemies) {
            if (e.stun > 0) {
                e.intentX = e.x;
                e.intentY = e.y;
            } else if (e.kind == Enemy.SLOW && ((turns + 1) & 1) != 0) {
                // Odd-numbered upcoming player turns are the slow shadow's resting beat.
                e.intentX = e.x;
                e.intentY = e.y;
            } else {
                reserved[e.y][e.x] = false;
                int[] next = nextStep(e, playerX, playerY, reserved);
                e.intentX = next[0];
                e.intentY = next[1];
            }
            reserved[e.intentY][e.intentX] = true;
        }
    }

    /** Terminal routes have no pending enemy turn, so their previews rest on current cells. */
    private void clearIntents() {
        for (Enemy enemy : enemies) {
            enemy.intentX = enemy.x;
            enemy.intentY = enemy.y;
        }
    }

    private int[] nextStep(Enemy enemy, int tx, int ty, boolean[][] reserved) {
        int sx = enemy.x, sy = enemy.y;
        int[][] prevX = new int[HEIGHT][WIDTH];
        int[][] prevY = new int[HEIGHT][WIDTH];
        boolean[][] seen = new boolean[HEIGHT][WIDTH];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{sx, sy});
        seen[sy][sx] = true;
        while (!queue.isEmpty()) {
            int[] p = queue.removeFirst();
            if (p[0] == tx && p[1] == ty) break;
            for (int d = 0; d < 4; d++) {
                int nx = p[0] + DX[d], ny = p[1] + DY[d];
                if (!inside(nx, ny) || seen[ny][nx] || tiles[ny][nx] == WALL
                        || reserved[ny][nx] && (nx != tx || ny != ty)) continue;
                seen[ny][nx] = true;
                prevX[ny][nx] = p[0];
                prevY[ny][nx] = p[1];
                queue.addLast(new int[]{nx, ny});
            }
        }
        if (!seen[ty][tx] || (sx == tx && sy == ty)) return new int[]{sx, sy};
        int x = tx, y = ty;
        while (prevX[y][x] != sx || prevY[y][x] != sy) {
            int px = prevX[y][x], py = prevY[y][x];
            x = px; y = py;
        }
        return new int[]{x, y};
    }

    private ArrayList<int[]> reachableFrom(int sx, int sy) {
        ArrayList<int[]> result = new ArrayList<>();
        boolean[][] seen = new boolean[HEIGHT][WIDTH];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{sx, sy});
        seen[sy][sx] = true;
        while (!queue.isEmpty()) {
            int[] p = queue.removeFirst();
            result.add(p);
            for (int d = 0; d < 4; d++) {
                int nx = p[0] + DX[d], ny = p[1] + DY[d];
                if (inside(nx, ny) && !seen[ny][nx] && tiles[ny][nx] != WALL) {
                    seen[ny][nx] = true;
                    queue.addLast(new int[]{nx, ny});
                }
            }
        }
        return result;
    }

    private static ArrayList<int[]> randomizedMonotonicPath(Random random) {
        ArrayList<Integer> steps = new ArrayList<>();
        for (int i = 0; i < WIDTH - 1; i++) steps.add(0); // right
        for (int i = 0; i < HEIGHT - 1; i++) steps.add(1); // up
        for (int i = steps.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int step = steps.get(i);
            steps.set(i, steps.get(j));
            steps.set(j, step);
        }
        return pathFromSteps(steps);
    }

    private static void placeLetters(int[][] tiles, Random random) {
        int[] xs = {1, 2, 3, 4};
        int[] ys = {1, 2, 3, 4, 5};
        shuffle(xs, random);
        shuffle(ys, random);
        int[] selectedX = {xs[0], xs[1], xs[2]};
        int[] selectedY = {ys[0], ys[1], ys[2]};
        java.util.Arrays.sort(selectedX);
        java.util.Arrays.sort(selectedY);
        for (int i = 0; i < LETTERS_TOTAL; i++) {
            int x = selectedX[i], y = selectedY[i];
            carveLConnector(tiles, START_X, START_Y, x, y, random.nextBoolean());
            tiles[y][x] = COLLECTIBLE;
        }
    }

    private static void shuffle(int[] values, Random random) {
        for (int i = values.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int value = values[i];
            values[i] = values[j];
            values[j] = value;
        }
    }

    private static void carveLConnector(int[][] tiles, int sx, int sy, int tx, int ty, boolean horizontalFirst) {
        int x = sx, y = sy;
        if (horizontalFirst) {
            while (x != tx) { x += x < tx ? 1 : -1; carveFloor(tiles, x, y); }
            while (y != ty) { y += y < ty ? 1 : -1; carveFloor(tiles, x, y); }
        } else {
            while (y != ty) { y += y < ty ? 1 : -1; carveFloor(tiles, x, y); }
            while (x != tx) { x += x < tx ? 1 : -1; carveFloor(tiles, x, y); }
        }
    }

    private static void carveFloor(int[][] tiles, int x, int y) {
        if (tiles[y][x] != COLLECTIBLE) tiles[y][x] = FLOOR;
    }

    private static ArrayList<int[]> monotonicPath(boolean upFirst) {
        ArrayList<Integer> steps = new ArrayList<>();
        if (upFirst) {
            for (int i = 0; i < HEIGHT - 1; i++) steps.add(1);
            for (int i = 0; i < WIDTH - 1; i++) steps.add(0);
        } else {
            for (int i = 0; i < WIDTH - 1; i++) steps.add(0);
            for (int i = 0; i < HEIGHT - 1; i++) steps.add(1);
        }
        return pathFromSteps(steps);
    }

    private static ArrayList<int[]> pathFromSteps(List<Integer> steps) {
        ArrayList<int[]> path = new ArrayList<>();
        int x = START_X, y = START_Y;
        path.add(new int[]{x, y});
        for (int step : steps) {
            if (step == 0) x++;
            else y--;
            path.add(new int[]{x, y});
        }
        return path;
    }

    private static int distinctPathTiles(List<int[]> a, List<int[]> b) {
        int distinct = 0;
        for (int[] p : a) {
            boolean found = false;
            for (int[] q : b) if (p[0] == q[0] && p[1] == q[1]) { found = true; break; }
            if (!found) distinct++;
        }
        return distinct;
    }

    private static void carve(int[][] tiles, List<int[]> path) {
        for (int[] p : path) tiles[p[1]][p[0]] = FLOOR;
    }

    private static boolean inside(int x, int y) {
        return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
    }

    private static int manhattan(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    private static long mixSeed(long seed, int route) {
        long z = seed ^ (0x9E3779B97F4A7C15L * route);
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    /** Compact hexadecimal save; malformed or inconsistent saves throw IllegalArgumentException. */
    public String serialize() {
        try {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(bytes);
            out.writeByte(SAVE_VERSION);
            out.writeInt(route); out.writeLong(seed);
            out.writeByte(playerX); out.writeByte(playerY);
            out.writeByte(exitX); out.writeByte(exitY);
            out.writeByte(hearts); out.writeByte(flares); out.writeInt(turns); out.writeByte(collected);
            out.writeBoolean(won); out.writeBoolean(lost);
            for (int y = 0; y < HEIGHT; y++) for (int x = 0; x < WIDTH; x++) out.writeByte(tiles[y][x]);
            out.writeByte(enemies.size());
            for (Enemy e : enemies) {
                out.writeByte(e.x); out.writeByte(e.y); out.writeByte(e.intentX); out.writeByte(e.intentY); out.writeByte(e.stun);
            out.writeByte(e.kind);
            }
            out.flush();
            return toHex(bytes.toByteArray());
        } catch (IOException impossible) {
            throw new IllegalStateException(impossible);
        }
    }

    public static GameState deserialize(String value) {
        if (value == null || value.length() > 4096) throw new IllegalArgumentException("invalid save");
        try {
            byte[] bytes = fromHex(value);
            DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytes));
            int version = in.readUnsignedByte();
            if (version != 1 && version != SAVE_VERSION) throw new IllegalArgumentException("unsupported save version");
            GameState s = new GameState();
            s.route = in.readInt(); s.seed = in.readLong();
            s.playerX = in.readUnsignedByte(); s.playerY = in.readUnsignedByte();
            s.exitX = in.readUnsignedByte(); s.exitY = in.readUnsignedByte();
            s.hearts = in.readUnsignedByte(); s.flares = in.readUnsignedByte(); s.turns = in.readInt(); s.collected = in.readUnsignedByte();
            s.won = in.readBoolean(); s.lost = in.readBoolean();
            s.tiles = new int[HEIGHT][WIDTH];
            for (int y = 0; y < HEIGHT; y++) for (int x = 0; x < WIDTH; x++) s.tiles[y][x] = in.readUnsignedByte();
            int count = in.readUnsignedByte();
            if (count > 2) throw new IllegalArgumentException("too many enemies");
            s.enemies = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                Enemy e = new Enemy(in.readUnsignedByte(), in.readUnsignedByte());
                e.intentX = in.readUnsignedByte(); e.intentY = in.readUnsignedByte(); e.stun = in.readUnsignedByte();
                if (version >= 2) e.kind = in.readUnsignedByte();
                s.enemies.add(e);
            }
            if (in.available() != 0) throw new IllegalArgumentException("trailing save data");
            s.validate();
            if (s.won || s.lost) s.clearIntents();
            return s;
        } catch (IOException | IllegalArgumentException ex) {
            if (ex instanceof IllegalArgumentException) throw (IllegalArgumentException) ex;
            throw new IllegalArgumentException("invalid save", ex);
        }
    }

    private void validate() {
        if (route < 1 || !inside(playerX, playerY) || !inside(exitX, exitY)
                || hearts > HEARTS || flares > 1 || turns < 0 || collected > 3
                || won && lost || enemies.size() > 2) throw new IllegalArgumentException("invalid save state");
        if (exitX != WIDTH - 1 || exitY != 0 || tiles[START_Y][START_X] == WALL
                || tiles[exitY][exitX] == WALL || tiles[playerY][playerX] == WALL) throw new IllegalArgumentException("invalid board");
        int collectibleTiles = 0;
        for (int y = 0; y < HEIGHT; y++) for (int x = 0; x < WIDTH; x++) {
            if (tiles[y][x] < FLOOR || tiles[y][x] > COLLECTIBLE) throw new IllegalArgumentException("invalid tile");
            if (tiles[y][x] == COLLECTIBLE) collectibleTiles++;
        }
        if (collectibleTiles + collected != LETTERS_TOTAL
                || (playerX == exitX && playerY == exitY && collected < LETTERS_REQUIRED)
                || (won && (playerX != exitX || playerY != exitY))
                || (won && collected < LETTERS_REQUIRED)
                || (lost != (hearts == 0))) throw new IllegalArgumentException("inconsistent save state");
        for (int i = 0; i < enemies.size(); i++) {
            Enemy e = enemies.get(i);
            if (!inside(e.x, e.y) || !inside(e.intentX, e.intentY) || e.stun > FLARE_STUN_MOVES
                    || (e.kind != Enemy.CHASER && e.kind != Enemy.SLOW)
                    || tiles[e.y][e.x] == WALL || tiles[e.intentY][e.intentX] == WALL
                    || (e.x == playerX && e.y == playerY)
                    || (e.stun > 0 && (e.intentX != e.x || e.intentY != e.y))
                    || (e.stun == 0 && manhattan(e.x, e.y, e.intentX, e.intentY) > 1))
                throw new IllegalArgumentException("invalid enemy");
            for (int j = 0; j < i; j++) if (enemies.get(j).x == e.x && enemies.get(j).y == e.y)
                throw new IllegalArgumentException("overlapping enemies");
        }
    }

    private static String toHex(byte[] bytes) {
        final char[] digits = "0123456789abcdef".toCharArray();
        char[] encoded = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; i++) {
            int value = bytes[i] & 0xff;
            encoded[i * 2] = digits[value >>> 4];
            encoded[i * 2 + 1] = digits[value & 0x0f];
        }
        return new String(encoded);
    }

    private static byte[] fromHex(String value) {
        if ((value.length() & 1) != 0) throw new IllegalArgumentException("invalid save length");
        byte[] bytes = new byte[value.length() / 2];
        for (int i = 0; i < bytes.length; i++) {
            int high = hexDigit(value.charAt(i * 2));
            int low = hexDigit(value.charAt(i * 2 + 1));
            if (high < 0 || low < 0) throw new IllegalArgumentException("invalid save encoding");
            bytes[i] = (byte) ((high << 4) | low);
        }
        return bytes;
    }

    private static int hexDigit(char value) {
        if (value >= '0' && value <= '9') return value - '0';
        if (value >= 'a' && value <= 'f') return value - 'a' + 10;
        if (value >= 'A' && value <= 'F') return value - 'A' + 10;
        return -1;
    }
}
