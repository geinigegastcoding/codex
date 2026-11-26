package com.lanternpost.game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.List;

/** Bounded BFS solver for checking actual route playability across generated boards. */
public final class RouteSimulation {
    private static final int MAX_STATES = 30000;
    private static final int[] DX = {1, -1, 0, 0, 0};
    private static final int[] DY = {0, 0, 1, -1, 0};
    private static final char[] MOVE = {'R', 'L', 'D', 'U', 'W'};

    private static final class Node {
        final GameState state;
        final Node parent;
        final char action;
        final int depth;

        Node(GameState state, Node parent, char action, int depth) {
            this.state = state;
            this.parent = parent;
            this.action = action;
            this.depth = depth;
        }
    }

    private static final class Result {
        boolean won;
        boolean exhausted;
        int visited;
        int turns;
        int hearts;
        int collected;
        int flaresRemaining;
        String actions;
    }

    public static void main(String[] args) {
        int[] routes = {1, 3, 4, 5, 10, 50};
        runExperiment("all3", routes, GameState.LETTERS_TOTAL, 1);
        runExperiment("flawless", routes, GameState.LETTERS_REQUIRED, 3);
        runExperiment("all3_flawless", routes, GameState.LETTERS_TOTAL, 3);
    }

    private static void runExperiment(String label, int[] routes, int requiredLetters, int minimumHearts) {
        int wins = 0, exhausted = 0, capped = 0, flareUses = 0;
        long started = System.currentTimeMillis();
        for (int route : routes) {
            ArrayList<Integer> turns = new ArrayList<>();
            ArrayList<Integer> hearts = new ArrayList<>();
            int routeWins = 0, routeExhausted = 0, routeCapped = 0, routeFlareUses = 0;
            int samplesPerRoute = 50;
            for (int i = 0; i < samplesPerRoute; i++) {
                long seed = i * 7919L - 500L;
                Result result = search(route, seed, requiredLetters, minimumHearts);
                if (result.won) {
                    wins++;
                    routeWins++;
                    turns.add(result.turns);
                    hearts.add(result.hearts);
                    if (result.flaresRemaining == 0) { flareUses++; routeFlareUses++; }
                } else if (result.exhausted) {
                    exhausted++;
                    routeExhausted++;
                    System.out.println("EXHAUSTED objective=" + label + " route=" + route + " seed=" + seed
                            + " states=" + result.visited);
                } else {
                    capped++;
                    routeCapped++;
                    System.out.println("SEARCH_LIMIT objective=" + label + " route=" + route + " seed=" + seed
                            + " states=" + result.visited);
                }
            }
            Collections.sort(turns);
            Collections.sort(hearts);
            System.out.println("OBJECTIVE=" + label + " route=" + route + " samples=" + samplesPerRoute
                    + " wins=" + routeWins + " exhausted=" + routeExhausted + " capped=" + routeCapped
                    + " turnsMin=" + min(turns) + " turnsMedian=" + percentile(turns, 50)
                    + " turnsP90=" + percentile(turns, 90) + " turnsMax=" + max(turns)
                    + " heartsMedian=" + percentile(hearts, 50) + " heartsMin=" + min(hearts)
                    + " flareUsed=" + routeFlareUses);
        }
        System.out.println("SUMMARY objective=" + label + " samples=" + (routes.length * 50)
                + " wins=" + wins + " exhausted=" + exhausted + " capped=" + capped
                + " flareUsed=" + flareUses + " elapsedMs=" + (System.currentTimeMillis() - started));
    }

    private static Result search(int route, long seed, int requiredLetters, int minimumHearts) {
        Result result = new Result();
        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator
                .comparingInt((Node node) -> node.depth + distanceToObjective(node.state, requiredLetters))
                .thenComparingInt(node -> node.depth)
                .thenComparingInt(node -> -node.state.hearts));
        Map<String, Integer> bestDepth = new HashMap<>();
        GameState initial = GameState.newRoute(route, seed);
        Node root = new Node(initial, null, 'S', 0);
        queue.add(root);
        bestDepth.put(key(initial), 0);

        while (!queue.isEmpty() && result.visited < MAX_STATES) {
            Node current = queue.remove();
            Integer knownDepth = bestDepth.get(key(current.state));
            if (knownDepth == null || knownDepth != current.depth) continue;
            result.visited++;
            if (current.state.won && current.state.collected >= requiredLetters
                    && current.state.hearts >= minimumHearts) {
                result.won = true;
                result.turns = current.depth;
                result.hearts = current.state.hearts;
                result.collected = current.state.collected;
                result.flaresRemaining = current.state.flares;
                result.actions = actions(current);
                return result;
            }
            if (current.state.lost || current.state.hearts < minimumHearts) continue;

            for (int i = 0; i < DX.length; i++) {
                int x = current.state.playerX + DX[i];
                int y = current.state.playerY + DY[i];
                // Model the proposed gate: exit is unavailable until two keepsakes are secured.
                if (x == current.state.exitX && y == current.state.exitY
                        && current.state.collected < requiredLetters) continue;
                GameState next = copy(current.state);
                if (next.move(x, y)) enqueue(next, current, MOVE[i], queue, bestDepth);
            }
            if (current.state.flares > 0) {
                GameState next = copy(current.state);
                if (next.flare()) enqueue(next, current, 'F', queue, bestDepth);
            }
        }
        result.exhausted = queue.isEmpty();
        return result;
    }

    private static void enqueue(GameState state, Node parent, char action, PriorityQueue<Node> queue,
                                Map<String, Integer> bestDepth) {
        String key = key(state);
        int depth = parent.depth + 1;
        Integer previous = bestDepth.get(key);
        if (previous == null || depth < previous) {
            bestDepth.put(key, depth);
            queue.add(new Node(state, parent, action, depth));
        }
    }

    private static int distanceToObjective(GameState state, int requiredLetters) {
        int remainingNeeded = requiredLetters - state.collected;
        if (remainingNeeded <= 0) return distance(state.playerX, state.playerY, state.exitX, state.exitY);
        int[][] keepsakes = new int[3][2];
        int count = 0;
        for (int y = 0; y < GameState.HEIGHT; y++) for (int x = 0; x < GameState.WIDTH; x++) {
            if (state.tiles[y][x] == GameState.COLLECTIBLE && count < keepsakes.length) {
                keepsakes[count][0] = x;
                keepsakes[count][1] = y;
                count++;
            }
        }
        if (count < remainingNeeded) return distance(state.playerX, state.playerY, state.exitX, state.exitY);
        int best = Integer.MAX_VALUE;
        for (int first = 0; first < count; first++) {
            int firstCost = distance(state.playerX, state.playerY, keepsakes[first][0], keepsakes[first][1]);
            if (remainingNeeded == 1) {
                best = Math.min(best, firstCost + distance(keepsakes[first][0], keepsakes[first][1], state.exitX, state.exitY));
            } else {
                for (int second = 0; second < count; second++) if (second != first) {
                    best = Math.min(best, firstCost
                            + distance(keepsakes[first][0], keepsakes[first][1], keepsakes[second][0], keepsakes[second][1])
                            + distance(keepsakes[second][0], keepsakes[second][1], state.exitX, state.exitY));
                }
            }
        }
        return best;
    }

    private static int distance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    private static GameState copy(GameState state) {
        return GameState.deserialize(state.serialize());
    }

    /** Exclude turns: it only increases, and must not make an otherwise repeated state unique. */
    private static String key(GameState s) {
        StringBuilder key = new StringBuilder(128);
        key.append(s.route).append('|').append(s.seed).append('|').append(s.playerX).append(',').append(s.playerY)
                .append('|').append(s.turns & 1).append('|').append(s.hearts).append('|').append(s.flares).append('|').append(s.collected)
                .append('|').append(s.won).append('|').append(s.lost).append('|');
        for (int[] row : s.tiles) for (int tile : row) key.append((char) ('0' + tile));
        key.append('|');
        for (GameState.Enemy e : s.enemies) key.append(e.x).append(',').append(e.y).append(',')
                .append(e.intentX).append(',').append(e.intentY).append(',').append(e.stun).append(',')
                .append(e.kind).append(';');
        return key.toString();
    }

    private static String actions(Node node) {
        StringBuilder result = new StringBuilder(node.depth);
        while (node.parent != null) {
            result.append(node.action);
            node = node.parent;
        }
        return result.reverse().toString();
    }

    private static int percentile(List<Integer> values, int percentile) {
        if (values.isEmpty()) return -1;
        int index = (int) Math.ceil((percentile / 100.0) * values.size()) - 1;
        return values.get(Math.max(0, Math.min(index, values.size() - 1)));
    }

    private static int min(List<Integer> values) { return values.isEmpty() ? -1 : values.get(0); }
    private static int max(List<Integer> values) { return values.isEmpty() ? -1 : values.get(values.size() - 1); }
}
