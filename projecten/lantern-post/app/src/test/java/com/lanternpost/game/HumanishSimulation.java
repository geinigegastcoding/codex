package com.lanternpost.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Bounded deterministic play-style simulation. The agent aims for two letters and the exit,
 * follows wall-aware shortest routes, avoids announced/current shadow danger, uses a flare when
 * close to danger, and sometimes chooses a safe but slightly worse local action. This is a tuning
 * signal, not a model of actual human fun or skill.
 */
public final class HumanishSimulation {
    private static final int[] DX = {1, -1, 0, 0, 0};
    private static final int[] DY = {0, 0, 1, -1, 0};
    private static final char[] ACTIONS = {'R', 'L', 'D', 'U', 'W'};
    private static final int MAX_TURNS = 120;
    private static final int SAMPLES_PER_ROUTE = 250;
    private static final long SEED_BASE = 0x4C414E5445524E50L;
    private static final double MISTAKE_CHANCE = 0.12;
    private static final double MISTAKE_SCORE_WINDOW = 5.5;

    private static final class Choice {
        final GameState state;
        final char action;
        final double score;

        Choice(GameState state, char action, double score) {
            this.state = state;
            this.action = action;
            this.score = score;
        }
    }

    private static final class Summary {
        int wins;
        int losses;
        int caps;
        int totalTurnsOnWin;
        int totalDamage;
        int totalFlareUses;
        int totalLettersOnWin;
        int mistakes;
        int samples;
    }

    public static void main(String[] args) {
        int[] routes = {1, 3, 4, 5, 6, 7, 8, 10, 50};
        for (int route : routes) simulateRoute(route);
        System.out.println("ASSUMPTIONS targetLetters=2 opportunisticThird=true mistakeChance="
                + MISTAKE_CHANCE + " safeScoreWindow=" + MISTAKE_SCORE_WINDOW
                + " maxTurns=" + MAX_TURNS + " samplesPerRoute=" + SAMPLES_PER_ROUTE
                + " seedFormula=SEED_BASE+route*1000003+sample*104729");
    }

    private static void simulateRoute(int route) {
        Summary summary = new Summary();
        long started = System.currentTimeMillis();
        for (int sample = 0; sample < SAMPLES_PER_ROUTE; sample++) {
            long gameSeed = SEED_BASE + route * 1_000_003L + sample * 104_729L;
            Random random = new Random(gameSeed ^ 0x484D4E53494DL);
            GameState state = GameState.newRoute(route, gameSeed);
            int[][] distances = allPairsDistances(state);
            int mistakes = 0;

            while (!state.won && !state.lost && state.turns < MAX_TURNS) {
                List<Choice> choices = choices(state, distances, random);
                if (choices.isEmpty()) break;
                Choice best = choices.get(0);
                for (Choice choice : choices) if (choice.score < best.score) best = choice;

                Choice selected = best;
                if (random.nextDouble() < MISTAKE_CHANCE) {
                    ArrayList<Choice> suboptimalSafeChoices = new ArrayList<>();
                    for (Choice choice : choices) {
                        if (choice != best && !choice.state.lost
                                && choice.score > best.score
                                && choice.score <= best.score + MISTAKE_SCORE_WINDOW) {
                            suboptimalSafeChoices.add(choice);
                        }
                    }
                    if (!suboptimalSafeChoices.isEmpty()) {
                        selected = suboptimalSafeChoices.get(random.nextInt(suboptimalSafeChoices.size()));
                        mistakes++;
                    }
                }
                state = selected.state;
            }

            summary.samples++;
            summary.totalDamage += 3 - state.hearts;
            summary.totalFlareUses += 1 - state.flares;
            summary.mistakes += mistakes;
            if (state.won) {
                summary.wins++;
                summary.totalTurnsOnWin += state.turns;
                summary.totalLettersOnWin += state.collected;
            } else if (state.lost) {
                summary.losses++;
                System.out.println("FAIL route=" + route + " sample=" + sample + " seed=" + gameSeed
                        + " outcome=lost turns=" + state.turns + " hearts=" + state.hearts
                        + " letters=" + state.collected + " flareUsed=" + (1 - state.flares)
                        + " mistakes=" + mistakes);
            } else {
                summary.caps++;
                System.out.println("FAIL route=" + route + " sample=" + sample + " seed=" + gameSeed
                        + " outcome=turn_cap turns=" + state.turns + " hearts=" + state.hearts
                        + " letters=" + state.collected + " flareUsed=" + (1 - state.flares)
                        + " mistakes=" + mistakes);
            }
        }
        double winRate = 100.0 * summary.wins / summary.samples;
        double turnsOnWin = summary.wins == 0 ? 0 : (double) summary.totalTurnsOnWin / summary.wins;
        double damagePerRun = (double) summary.totalDamage / summary.samples;
        double flareUseRate = 100.0 * summary.totalFlareUses / summary.samples;
        double lettersOnWin = summary.wins == 0 ? 0 : (double) summary.totalLettersOnWin / summary.wins;
        System.out.printf(java.util.Locale.ROOT,
                "SUMMARY route=%d samples=%d wins=%d losses=%d turnCaps=%d winRate=%.1f%% "
                        + "avgTurnsOnWin=%.2f avgDamagePerRun=%.2f flareUsed=%d flareUseRate=%.1f%% "
                        + "avgLettersOnWin=%.2f suboptimalChoices=%d elapsedMs=%d%n",
                route, summary.samples, summary.wins, summary.losses, summary.caps, winRate,
                turnsOnWin, damagePerRun, summary.totalFlareUses, flareUseRate,
                lettersOnWin, summary.mistakes, System.currentTimeMillis() - started);
    }

    private static List<Choice> choices(GameState state, int[][] distances, Random random) {
        ArrayList<Choice> result = new ArrayList<>(6);
        for (int i = 0; i < DX.length; i++) {
            GameState next = copy(state);
            if (next.move(state.playerX + DX[i], state.playerY + DY[i])) {
                result.add(new Choice(next, ACTIONS[i], score(next, distances) + random.nextDouble() * 0.35));
            }
        }
        if (state.flares > 0) {
            GameState next = copy(state);
            if (next.flare()) {
                double threatAdjustment = isThreatened(state) ? -2.0 : 1.5;
                result.add(new Choice(next, 'F', score(next, distances) + threatAdjustment
                        + random.nextDouble() * 0.35));
            }
        }
        return result;
    }

    private static double score(GameState state, int[][] distances) {
        if (state.won) return -1000;
        if (state.lost) return 1000;

        double score = objectiveDistance(state, distances);
        for (GameState.Enemy enemy : state.enemies) {
            if (enemy.stun > 0) continue;
            int currentDistance = manhattan(state.playerX, state.playerY, enemy.x, enemy.y);
            int intentDistance = manhattan(state.playerX, state.playerY, enemy.intentX, enemy.intentY);
            if (intentDistance == 0) score += 5.0;
            else if (intentDistance == 1) score += 1.8;
            if (currentDistance == 1) score += 2.4;
        }
        return score;
    }

    private static boolean isThreatened(GameState state) {
        for (GameState.Enemy enemy : state.enemies) {
            if (enemy.stun == 0 && (manhattan(state.playerX, state.playerY, enemy.x, enemy.y) <= 1
                    || manhattan(state.playerX, state.playerY, enemy.intentX, enemy.intentY) <= 1)) {
                return true;
            }
        }
        return false;
    }

    private static int objectiveDistance(GameState state, int[][] distances) {
        int needed = Math.max(0, GameState.LETTERS_REQUIRED - state.collected);
        int player = index(state.playerX, state.playerY);
        int exit = index(state.exitX, state.exitY);
        if (needed == 0) return distances[player][exit];

        int[] letters = new int[GameState.LETTERS_TOTAL];
        int count = 0;
        for (int y = 0; y < GameState.HEIGHT; y++) {
            for (int x = 0; x < GameState.WIDTH; x++) {
                if (state.tiles[y][x] == GameState.COLLECTIBLE) letters[count++] = index(x, y);
            }
        }
        if (count < needed) return 1000;
        return objectiveDistance(player, exit, letters, count, needed, 0, 0, distances);
    }

    private static int objectiveDistance(int position, int exit, int[] letters, int count,
                                         int needed, int depth, int usedMask, int[][] distances) {
        if (depth == needed) return distances[position][exit];
        int best = Integer.MAX_VALUE / 4;
        for (int i = 0; i < count; i++) {
            if ((usedMask & (1 << i)) != 0) continue;
            int tail = objectiveDistance(letters[i], exit, letters, count, needed,
                    depth + 1, usedMask | (1 << i), distances);
            best = Math.min(best, distances[position][letters[i]] + tail);
        }
        return best;
    }

    private static int[][] allPairsDistances(GameState state) {
        int cells = GameState.WIDTH * GameState.HEIGHT;
        int[][] result = new int[cells][cells];
        for (int source = 0; source < cells; source++) {
            for (int target = 0; target < cells; target++) result[source][target] = 1000;
            int sx = source % GameState.WIDTH, sy = source / GameState.WIDTH;
            if (state.tiles[sy][sx] == GameState.WALL) continue;
            int[] queue = new int[cells];
            int head = 0, tail = 0;
            queue[tail++] = source;
            result[source][source] = 0;
            while (head < tail) {
                int current = queue[head++];
                int x = current % GameState.WIDTH, y = current / GameState.WIDTH;
                for (int direction = 0; direction < 4; direction++) {
                    int nx = x + DX[direction], ny = y + DY[direction];
                    if (nx < 0 || nx >= GameState.WIDTH || ny < 0 || ny >= GameState.HEIGHT
                            || state.tiles[ny][nx] == GameState.WALL) continue;
                    int next = index(nx, ny);
                    if (result[source][next] != 1000) continue;
                    result[source][next] = result[source][current] + 1;
                    queue[tail++] = next;
                }
            }
        }
        return result;
    }

    private static GameState copy(GameState state) {
        return GameState.deserialize(state.serialize());
    }

    private static int index(int x, int y) { return y * GameState.WIDTH + x; }

    private static int manhattan(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }
}
