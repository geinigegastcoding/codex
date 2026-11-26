package com.lanternpost.game;

import java.util.Random;

/** Fixed-seed stress checks for generated boards, transitions, and persisted states. */
public final class DeepAuditTest {
    public static void main(String[] args) {
        generatedBoardsAndSavesStayValid();
        randomActionsPreserveStateInvariants();
        System.out.println("DeepAuditTest: all checks passed");
    }

    private static void generatedBoardsAndSavesStayValid() {
        int[] routes = {1, 2, 3, 50, 1000};
        for (int route : routes) {
            for (long seed = -2000; seed < 2000; seed++) {
                GameState state = GameState.newRoute(route, seed);
                check(state.enemies.size() == (route >= 5 ? 2 : 1), "route enemy count");
                check(state.tiles[state.playerY][state.playerX] == GameState.FLOOR, "clear spawn tile");
                check(state.tiles[state.exitY][state.exitX] == GameState.FLOOR, "clear exit tile");
                assertInvariant(state);
                String saved = state.serialize();
                check(saved.equals(GameState.deserialize(saved).serialize()), "generated save round trip");
            }
        }
    }

    private static void randomActionsPreserveStateInvariants() {
        for (long seed = 0; seed < 500; seed++) {
            int route = seed % 4 == 0 ? 1 : seed % 4 == 1 ? 2 : seed % 4 == 2 ? 3 : 50;
            GameState state = GameState.newRoute(route, seed * 104729L - 9001L);
            Random random = new Random(seed ^ 0x5EEDBEEFL);
            for (int turn = 0; turn < 160 && !state.won && !state.lost; turn++) {
                if (random.nextInt(10) == 0 && state.flares > 0) state.flare();
                else {
                    int direction = random.nextInt(5);
                    int x = state.playerX + (direction == 0 ? 1 : direction == 1 ? -1 : 0);
                    int y = state.playerY + (direction == 2 ? 1 : direction == 3 ? -1 : 0);
                    state.move(x, y);
                }
                assertInvariant(state);
                String saved = state.serialize();
                state = GameState.deserialize(saved);
                check(saved.equals(state.serialize()), "state survives a save boundary after every attempted action");
            }
        }
    }

    private static void assertInvariant(GameState state) {
        int collectibles = 0;
        for (int[] row : state.tiles) {
            for (int tile : row) if (tile == GameState.COLLECTIBLE) collectibles++;
        }
        check(collectibles + state.collected == GameState.LETTERS_TOTAL, "letters remain conserved");
        for (int i = 0; i < state.enemies.size(); i++) {
            GameState.Enemy enemy = state.enemies.get(i);
            check(enemy.x != state.playerX || enemy.y != state.playerY, "shadow never overlaps courier");
            for (int j = 0; j < i; j++) {
                GameState.Enemy other = state.enemies.get(j);
                check(enemy.x != other.x || enemy.y != other.y, "shadows never overlap each other");
            }
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
