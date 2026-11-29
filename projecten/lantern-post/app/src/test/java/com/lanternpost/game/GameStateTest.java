package com.lanternpost.game;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** Dependency-free intent tests. Run with java com.lanternpost.game.GameStateTest. */
public final class GameStateTest {
    public static void main(String[] args) {
        deterministicRoutesArePlayable();
        sampledRoutesStayVariedAndValid();
        lockedExitDoesNotConsumeATurn();
        threatenedDoorIsSafeAndTerminalForecastsAreCleared();
        occupiedDoorIsSafeBeforeShadowContact();
        terminalLossClearsForecasts();
        forecastMatchesEnemyMovement();
        slowShadowUsesHonestAlternatingTelegraph();
        slowShadowTelegraphSurvivesMoveAndHitRelocation();
        slowShadowIntroductionGraceIsVisibleAndSaved();
        saveV1FixtureLoadsAsChasers();
        relocationPreservesOtherEnemyForecast();
        collectiblesCountOnlyOnce();
        thirdLetterCanBeCollectedAsABonus();
        collisionsAndFlareHaveClearCosts();
        saveResumePreservesFuturePlay();
        invalidSavesAreRejected();
        System.out.println("GameStateTest: all checks passed");
    }

    private static void deterministicRoutesArePlayable() {
        for (int route = 1; route <= 12; route++) {
            GameState a = GameState.newRoute(route, 982345L);
            GameState b = GameState.newRoute(route, 982345L);
            check(Arrays.deepEquals(a.tiles, b.tiles), "same seed must generate same tiles");
            check(a.serialize().equals(b.serialize()), "same seed must generate same route state");
            check(a.enemies.size() == (route >= 5 ? 2 : 1), "shadow count follows route difficulty");
            if (route >= 5) check(a.enemies.get(1).kind == GameState.Enemy.SLOW,
                    "route five introduces one slow shadow");
            else for (GameState.Enemy enemy : a.enemies) check(enemy.kind == GameState.Enemy.CHASER,
                    "early routes keep ordinary chasers");
            check(reachable(a), "exit must be reachable");
            int found = 0;
            int[] letterX = new int[3], letterY = new int[3];
            for (int y = 0; y < GameState.HEIGHT; y++) for (int x = 0; x < GameState.WIDTH; x++) {
                if (a.tiles[y][x] == GameState.COLLECTIBLE) {
                    letterX[found] = x;
                    letterY[found] = y;
                    found++;
                    check(reachable(a, x, y), "every collectible must be reachable");
                }
            }
            check(found == 3, "every route has three reachable collectibles");
            sortLettersByX(letterX, letterY);
            check(letterX[0] < letterX[1] && letterX[1] < letterX[2]
                    && letterY[0] < letterY[1] && letterY[1] < letterY[2],
                    "letter positions increase strictly in both coordinates");
            check(maxLettersOnMonotonicPath(a) <= 1,
                    "no monotonic start-to-exit path can collect more than one letter");
            check(countMonotonicPaths(a) >= 2, "every route preserves meaningful alternative paths");
        }
    }

    private static void sampledRoutesStayVariedAndValid() {
        Set<String> layouts = new HashSet<>();
        for (long seed = 0; seed < 300; seed++) {
            GameState s = GameState.newRoute(3, seed);
            layouts.add(Arrays.deepToString(s.tiles));
            check(reachable(s), "sampled route exit remains reachable");
            check(countCollectibles(s) == 3, "sampled route always contains three collectibles");
            check(maxLettersOnMonotonicPath(s) <= 1, "sampled route cannot collect two letters on a monotonic rush");
            check(countMonotonicPaths(s) >= 2, "sampled route has two monotonic solutions");
            GameState restored = GameState.deserialize(s.serialize());
            check(s.serialize().equals(restored.serialize()), "sampled generated save validates and round trips");
            check(s.serialize().matches("[0-9a-f]+"), "save encoding uses Android API 24-safe hexadecimal");
        }
        check(layouts.size() > 250, "seed changes produce varied layouts");
    }

    private static void lockedExitDoesNotConsumeATurn() {
        GameState s = GameState.newRoute(1, 411L);
        s.playerX = s.exitX - 1;
        s.playerY = s.exitY;
        int oldTurns = s.turns, oldHearts = s.hearts, oldFlares = s.flares;
        int oldPlayerX = s.playerX, oldPlayerY = s.playerY;
        int[] enemyPositions = new int[s.enemies.size() * 2];
        for (int i = 0; i < s.enemies.size(); i++) {
            enemyPositions[i * 2] = s.enemies.get(i).x;
            enemyPositions[i * 2 + 1] = s.enemies.get(i).y;
        }
        check(!s.move(s.exitX, s.exitY), "exit rejects entry before two letters");
        check(s.turns == oldTurns && s.hearts == oldHearts && s.flares == oldFlares
                && s.playerX == oldPlayerX && s.playerY == oldPlayerY,
                "locked exit attempt consumes no turn or resource and does not move");
        for (int i = 0; i < s.enemies.size(); i++)
            check(s.enemies.get(i).x == enemyPositions[i * 2] && s.enemies.get(i).y == enemyPositions[i * 2 + 1],
                    "locked exit attempt does not advance shadows");

        int removed = 0;
        for (int y = 0; y < GameState.HEIGHT && removed < GameState.LETTERS_REQUIRED; y++)
            for (int x = 0; x < GameState.WIDTH && removed < GameState.LETTERS_REQUIRED; x++)
                if (s.tiles[y][x] == GameState.COLLECTIBLE) {
                    s.tiles[y][x] = GameState.FLOOR;
                    removed++;
                }
        s.collected = GameState.LETTERS_REQUIRED;
        check(s.move(s.exitX, s.exitY) && s.won, "exit opens after two letters; third is optional bonus");
        check(GameState.deserialize(s.serialize()).won, "a valid completed route survives save and restore");
    }

    private static void threatenedDoorIsSafeAndTerminalForecastsAreCleared() {
        GameState s = GameState.newRoute(1, 7051L);
        s.playerX = 4; s.playerY = 0;
        s.tiles[0][4] = GameState.FLOOR;
        s.tiles[1][5] = GameState.FLOOR;
        int toRemove = 2;
        for (int y = 0; y < GameState.HEIGHT && toRemove > 0; y++) {
            for (int x = 0; x < GameState.WIDTH && toRemove > 0; x++) {
                if (s.tiles[y][x] == GameState.COLLECTIBLE) {
                    s.tiles[y][x] = GameState.FLOOR;
                    toRemove--;
                }
            }
        }
        check(toRemove == 0, "test state removes two actual keepsakes before unlocking the exit");
        s.collected = GameState.LETTERS_REQUIRED;
        s.hearts = 1;
        GameState.Enemy shadow = s.enemies.get(0);
        shadow.x = 5; shadow.y = 1; shadow.intentX = s.exitX; shadow.intentY = s.exitY; shadow.stun = 0;
        check(shadow.intentX == s.exitX && shadow.intentY == s.exitY,
                "active shadow visibly telegraphs the unlocked exit before delivery");
        int turnsBefore = s.turns;
        check(s.move(s.exitX, s.exitY), "entering the threatened unlocked door is accepted");
        check(s.won && !s.lost && s.hearts == 1 && s.turns == turnsBefore + 1,
                "safe extraction wins immediately without resolving the shadow or losing a heart");
        check(shadow.intentX == shadow.x && shadow.intentY == shadow.y,
                "won state clears the unused enemy forecast");
        GameState restored = GameState.deserialize(s.serialize());
        check(restored.won && restored.hearts == 1
                        && restored.enemies.get(0).intentX == restored.enemies.get(0).x
                        && restored.enemies.get(0).intentY == restored.enemies.get(0).y
                        && s.serialize().equals(restored.serialize()),
                "safe-exit state round-trips without a misleading pending target");
        shadow.intentX = s.exitX; shadow.intentY = s.exitY;
        GameState migrated = GameState.deserialize(s.serialize());
        check(migrated.won && migrated.enemies.get(0).intentX == migrated.enemies.get(0).x
                        && migrated.enemies.get(0).intentY == migrated.enemies.get(0).y,
                "older v2 won saves normalize a stale attack forecast on load");
    }

    private static void terminalLossClearsForecasts() {
        GameState s = GameState.newRoute(1, 7052L);
        s.tiles[5][2] = GameState.FLOOR;
        s.tiles[4][2] = GameState.FLOOR;
        s.playerX = 2; s.playerY = 5;
        s.hearts = 1;
        GameState.Enemy shadow = s.enemies.get(0);
        shadow.x = 2; shadow.y = 4; shadow.intentX = 2; shadow.intentY = 5; shadow.stun = 0;
        check(s.move(s.playerX, s.playerY), "waiting resolves the already-telegraphed lethal attack");
        check(s.lost && s.hearts == 0, "last-heart hit ends the route");
        check(shadow.intentX == shadow.x && shadow.intentY == shadow.y,
                "lost state clears the unused enemy forecast");
        GameState restored = GameState.deserialize(s.serialize());
        check(restored.lost && restored.enemies.get(0).intentX == restored.enemies.get(0).x
                        && restored.enemies.get(0).intentY == restored.enemies.get(0).y
                        && s.serialize().equals(restored.serialize()),
                "lost state round-trips without a misleading pending target");
    }

    private static void occupiedDoorIsSafeBeforeShadowContact() {
        GameState s = GameState.newRoute(1, 7053L);
        s.playerX = s.exitX - 1; s.playerY = s.exitY;
        s.tiles[s.playerY][s.playerX] = GameState.FLOOR;
        int toRemove = 2;
        for (int y = 0; y < GameState.HEIGHT && toRemove > 0; y++) {
            for (int x = 0; x < GameState.WIDTH && toRemove > 0; x++) {
                if (s.tiles[y][x] == GameState.COLLECTIBLE) {
                    s.tiles[y][x] = GameState.FLOOR;
                    toRemove--;
                }
            }
        }
        check(toRemove == 0, "test state has two collected letters before the door");
        s.collected = GameState.LETTERS_REQUIRED;
        s.hearts = 1;
        GameState.Enemy shadow = s.enemies.get(0);
        shadow.x = s.exitX; shadow.y = s.exitY;
        shadow.intentX = s.exitX; shadow.intentY = s.exitY; shadow.stun = 0;
        check(s.move(s.exitX, s.exitY), "courier can enter an unlocked door occupied by a shadow");
        check(s.won && !s.lost && s.hearts == 1,
                "door victory resolves before shadow contact and preserves the final heart");
        check((shadow.x != s.playerX || shadow.y != s.playerY)
                        && shadow.intentX == shadow.x && shadow.intentY == shadow.y,
                "terminal relocation prevents overlap and leaves no pending forecast");
        GameState restored = GameState.deserialize(s.serialize());
        check(restored.won && restored.hearts == 1
                        && restored.enemies.get(0).intentX == restored.enemies.get(0).x
                        && restored.enemies.get(0).intentY == restored.enemies.get(0).y,
                "occupied-door victory remains valid after save and restore");
    }

    private static void forecastMatchesEnemyMovement() {
        boolean exercised = false;
        for (int route = 1; route <= 20 && !exercised; route++) {
            GameState s = GameState.newRoute(route, route * 71L);
            GameState.Enemy e = s.enemies.get(0);
            int tx = e.intentX, ty = e.intentY;
            if ((tx == s.playerX && ty == s.playerY) || (tx == e.x && ty == e.y)) continue;
            check(s.move(s.playerX, s.playerY), "waiting is a valid turn");
            check(e.x == tx && e.y == ty, "enemy must move to the pre-turn telegraphed destination");
            exercised = true;
        }
        check(exercised, "test found a non-collision enemy move");
    }

    private static void slowShadowUsesHonestAlternatingTelegraph() {
        GameState s = GameState.newRoute(8, 8271L);
        GameState.Enemy slow = s.enemies.get(1);
        check(slow.kind == GameState.Enemy.SLOW, "later route's second shadow is slow");
        check(slow.intentX == slow.x && slow.intentY == slow.y,
                "turn zero previews the slow shadow's first resting beat");
        int x = slow.x, y = slow.y;
        check(s.move(s.playerX, s.playerY), "wait advances turn one");
        check(slow.x == x && slow.y == y && s.turns == 1,
                "slow shadow rests on odd-numbered player turns");
        check(slow.intentX != slow.x || slow.intentY != slow.y,
                "after resting, the next preview announces the even-turn chase step");

        int forecastX = slow.intentX, forecastY = slow.intentY;
        GameState restored = GameState.deserialize(s.serialize());
        check(restored.enemies.get(1).kind == GameState.Enemy.SLOW,
                "v2 save preserves slow type and beat state");
        int moveX = restored.playerX + 1, moveY = restored.playerY;
        if (moveX >= GameState.WIDTH || restored.tiles[moveY][moveX] == GameState.WALL
                || occupiedOrForecast(restored, moveX, moveY)) {
            moveX = restored.playerX;
            moveY = restored.playerY - 1;
        }
        check(restored.move(moveX, moveY), "legal movement resolves forecast even after resume");
        GameState.Enemy resumedSlow = restored.enemies.get(1);
        check(resumedSlow.x == forecastX && resumedSlow.y == forecastY,
                "slow shadow takes the announced destination on its moving beat");
        s.move(moveX, moveY);
        check(s.serialize().equals(restored.serialize()), "save/resume stays identical across a slow-shadow move");

        // A flare consumes an action without moving shadows, but it still advances the beat.
        check(s.flare(), "flare is valid during a route");
        check(s.turns == 3 && s.enemies.get(1).stun == 3,
                "flare advances the action count and applies stun without moving the slow shadow");
        for (int i = 0; i < 3; i++) {
            int sx = slow.x, sy = slow.y;
            int announcedX = slow.intentX, announcedY = slow.intentY;
            check(s.move(s.playerX, s.playerY), "wait burns one stunned turn");
            check(slow.x == sx && slow.y == sy,
                    "stun overrides slow cadence and prevents movement");
            check(slow.stun == 2 - i, "stun duration decrements once per player action");
            if (slow.stun == 0) {
                check(slow.intentX == slow.x && slow.intentY == slow.y,
                        "telegraph after stun expiry respects the next odd resting beat");
            } else {
                check(slow.intentX == slow.x && slow.intentY == slow.y,
                        "stunned shadow telegraphs its stationary position");
            }
        }
        int nextX = slow.intentX, nextY = slow.intentY;
        check(s.move(s.playerX, s.playerY), "post-stun resting beat resolves");
        check(slow.x == nextX && slow.y == nextY,
                "slow shadow honors stationary post-stun preview");
        nextX = slow.intentX; nextY = slow.intentY;
        check(s.move(s.playerX, s.playerY), "next active beat resolves");
        check(slow.x == nextX && slow.y == nextY,
                "slow shadow honors the next moving preview after stun");
    }

    private static void slowShadowTelegraphSurvivesMoveAndHitRelocation() {
        GameState s = GameState.newRoute(8, 992L);
        for (int[] row : s.tiles) Arrays.fill(row, GameState.FLOOR);
        s.playerX = 2; s.playerY = 4;
        GameState.Enemy ordinary = s.enemies.get(0), slow = s.enemies.get(1);
        ordinary.x = 0; ordinary.y = 0; ordinary.intentX = 0; ordinary.intentY = 0;
        slow.x = 3; slow.y = 4; slow.intentX = 2; slow.intentY = 4; slow.stun = 0;
        int before = s.hearts;
        check(s.move(3, 4), "stepping into a slow shadow is a valid contact");
        check(s.hearts == before - 1 && slow.stun == 2,
                "contact damages once and relocates/stuns the slow shadow");
        check(slow.intentX == slow.x && slow.intentY == slow.y,
                "relocated slow shadow previews its stationary stunned tile");

        check(s.move(s.playerX, s.playerY) && slow.stun == 1,
                "first post-hit action keeps the slow shadow stunned");
        check(s.move(s.playerX, s.playerY) && slow.stun == 0,
                "second post-hit action expires stun without an unannounced move");
        int tx = slow.intentX, ty = slow.intentY;
        int safeX = s.playerX + 1, safeY = s.playerY;
        if ((safeX == tx && safeY == ty) || safeX >= GameState.WIDTH) {
            safeX = s.playerX - 1;
            if ((safeX == tx && safeY == ty) || safeX < 0) {
                safeX = s.playerX; safeY = s.playerY + 1;
            }
        }
        check(s.move(safeX, safeY), "next alternating beat resolves after stun expiry");
        check(slow.x == tx && slow.y == ty,
                "slow shadow follows its preview after stun expiry and relocation");
    }

    private static void slowShadowIntroductionGraceIsVisibleAndSaved() {
        for (int route = 5; route <= 7; route++) {
            GameState s = GameState.newRoute(route, 1000L + route);
            GameState.Enemy slow = s.enemies.get(1);
            check(slow.kind == GameState.Enemy.SLOW && slow.stun == 3,
                    "first slow-shadow routes begin with three visible safe moves");
            check(slow.intentX == slow.x && slow.intentY == slow.y,
                    "grace-period shadow's preview remains stationary");
            for (int left = 2; left >= 0; left--) {
                GameState restored = GameState.deserialize(s.serialize());
                check(restored.enemies.get(1).stun == slow.stun,
                        "save/resume preserves remaining introduction grace");
                check(s.move(s.playerX, s.playerY), "wait advances the grace period");
                check(restored.move(restored.playerX, restored.playerY)
                                && s.serialize().equals(restored.serialize()),
                        "resumed route advances identically during the introduction grace");
                slow = s.enemies.get(1);
                check(slow.stun == left, "grace lasts exactly three player actions");
                if (slow.stun > 0) check(slow.x == slow.intentX && slow.y == slow.intentY,
                        "grace-period shadow remains truthfully stationary");
                else check(Math.abs(slow.x - slow.intentX) + Math.abs(slow.y - slow.intentY) <= 1,
                        "after grace, slow shadow previews a legal next action");
            }
        }
        GameState established = GameState.newRoute(8, 1008L);
        check(established.enemies.get(1).stun == 0,
                "after introduction routes the slow shadow starts active");
    }

    private static boolean occupiedOrForecast(GameState s, int x, int y) {
        for (GameState.Enemy enemy : s.enemies) {
            if (enemy.x == x && enemy.y == y) return true;
            if (enemy.stun == 0 && enemy.intentX == x && enemy.intentY == y) return true;
        }
        return false;
    }

    private static void saveV1FixtureLoadsAsChasers() {
        // Fixed v1-format route save captured from the pre-slow-shadow schema (72-byte payload).
        String fixture = "0100000001000000000000000000060500030100000000000000000000000000000200000000000002000000000000020000000000000000000000000000000000000000010204010400";
        GameState legacy = GameState.deserialize(fixture);
        check(legacy.route == 1 && legacy.seed == 0L && legacy.enemies.size() == 1,
                "v1 fixture restores its route and enemy data");
        check(legacy.enemies.get(0).kind == GameState.Enemy.CHASER,
                "v1 saves default all shadows to chaser behavior");
        GameState roundTrip = GameState.deserialize(legacy.serialize());
        check(roundTrip.enemies.get(0).kind == GameState.Enemy.CHASER
                        && legacy.serialize().equals(roundTrip.serialize()),
                "legacy save upgrades cleanly to exact v2 round trip");
        expectInvalidSave("0300000001000000000000000000060500030100000000000000000000000000000200000000000002000000000000020000000000000000000000000000000000000000010204010400");
    }

    private static void relocationPreservesOtherEnemyForecast() {
        GameState s = GameState.newRoute(5, 712L);
        check(s.enemies.size() == 2, "route five has two shadows for forecast test");
        for (int y = 0; y < GameState.HEIGHT; y++) Arrays.fill(s.tiles[y], GameState.WALL);
        s.tiles[5][2] = GameState.FLOOR; // courier
        s.tiles[4][2] = GameState.FLOOR; // shadow to be hit
        s.tiles[4][3] = GameState.FLOOR; // other shadow
        s.tiles[5][3] = GameState.FLOOR; // its announced destination
        s.tiles[0][0] = GameState.FLOOR; // only unreserved relocation destination
        s.playerX = 2; s.playerY = 5;
        GameState.Enemy hit = s.enemies.get(0);
        GameState.Enemy active = s.enemies.get(1);
        hit.x = 2; hit.y = 4; hit.intentX = 2; hit.intentY = 5; hit.stun = 0;
        active.kind = GameState.Enemy.CHASER;
        active.x = 3; active.y = 4; active.intentX = 3; active.intentY = 5; active.stun = 0;
        int forecastX = active.intentX, forecastY = active.intentY;
        check(s.move(s.playerX, s.playerY), "wait resolves simultaneous preview");
        check(active.x == forecastX && active.y == forecastY,
                "other shadow reaches its predeclared destination after relocation");
        check(hit.x != forecastX || hit.y != forecastY,
                "relocated shadow avoids the active shadow's reserved destination");
    }

    private static void collectiblesCountOnlyOnce() {
        GameState s = GameState.newRoute(1, 5L);
        int cx = -1, cy = -1;
        for (int y = 0; y < GameState.HEIGHT; y++) for (int x = 0; x < GameState.WIDTH; x++)
            if (s.tiles[y][x] == GameState.COLLECTIBLE) { cx = x; cy = y; break; }
        if (cx < 0) return; // Tiny boards still remain valid if generation ever changes.
        ArrayDeque<int[]> path = path(s, cx, cy);
        while (!path.isEmpty()) {
            int[] p = path.removeFirst();
            check(s.move(p[0], p[1]), "every path step should be legal");
        }
        check(s.collected == 1 && s.tiles[cy][cx] == GameState.FLOOR, "collectible increments once and is removed");
    }

    private static void thirdLetterCanBeCollectedAsABonus() {
        GameState s = GameState.newRoute(2, 518L);
        for (GameState.Enemy enemy : s.enemies) enemy.stun = 1000;
        while (s.collected < GameState.LETTERS_TOTAL) {
            int tx = -1, ty = -1;
            for (int y = 0; y < GameState.HEIGHT; y++) for (int x = 0; x < GameState.WIDTH; x++)
                if (s.tiles[y][x] == GameState.COLLECTIBLE) { tx = x; ty = y; }
            check(tx >= 0, "remaining bonus letter exists");
            ArrayDeque<int[]> steps = path(s, tx, ty);
            while (!steps.isEmpty()) {
                int[] p = steps.removeFirst();
                check(s.move(p[0], p[1]), "all three letters can be reached without entering the exit");
            }
        }
        check(s.collected == 3, "third letter increments the bonus count");
        ArrayDeque<int[]> toExit = path(s, s.exitX, s.exitY);
        while (!toExit.isEmpty()) {
            int[] p = toExit.removeFirst();
            check(s.move(p[0], p[1]), "exit remains reachable after collecting the bonus letter");
        }
        check(s.won && s.collected == GameState.LETTERS_TOTAL, "third letter is preserved as a completion bonus");
    }

    private static void collisionsAndFlareHaveClearCosts() {
        GameState s = GameState.newRoute(1, 17L);
        GameState.Enemy e = s.enemies.get(0);
        // On the guaranteed open column, put the announced destination one step ahead.
        e.x = 0; e.y = 4; e.intentX = 0; e.intentY = 5; e.stun = 0;
        int before = s.hearts;
        check(s.move(0, 5), "stepping onto the announced destination is legal");
        check(s.hearts == before - 1, "announced shadow contact costs exactly one heart");
        check(e.stun == 2 && !(e.x == s.playerX && e.y == s.playerY), "collision safely relocates and stuns for two full following moves");
        check(s.move(s.playerX, s.playerY) && e.stun == 1, "first full post-hit move remains protected");
        check(s.move(s.playerX, s.playerY) && e.stun == 0 && s.hearts == before - 1,
                "second full post-hit move remains protected without unfair repeat damage");

        check(s.flare(), "one route flare is available");
        check(s.flares == 0 && s.turns == 4, "flare consumes its charge and one turn");
        for (GameState.Enemy shadow : s.enemies) check(shadow.stun == 3, "flare stuns all shadows for three following moves");
        int heartsAfterFlare = s.hearts;
        int stunnedX = e.x, stunnedY = e.y;
        check(s.move(stunnedX, stunnedY), "courier may safely pass onto a stunned shadow cell");
        check(s.hearts == heartsAfterFlare && e.stun == 2 && !(e.x == s.playerX && e.y == s.playerY),
                "flare makes contact harmless and keeps the shadow out of the courier cell");

        // Force two contacts in separate turns to prove zero hearts is terminal and resets per route.
        s.hearts = 1;
        e.stun = 0;
        e.x = 0; e.y = s.playerY - 1;
        e.intentX = s.playerX; e.intentY = s.playerY;
        check(s.move(s.playerX, s.playerY), "last-heart collision is accepted");
        check(s.hearts == 0 && s.lost, "zero hearts ends the route");
        check(!s.move(s.playerX, s.playerY) && !s.flare(), "terminal route rejects actions");
        GameState next = GameState.newRoute(2, 19L);
        check(next.hearts == 3 && next.flares == 1 && !next.lost, "new route restores health and flare");
    }

    private static void saveResumePreservesFuturePlay() {
        GameState original = GameState.newRoute(4, 887766L);
        original.move(original.playerX, original.playerY);
        original.flare();
        GameState restored = GameState.deserialize(original.serialize());
        check(original.serialize().equals(restored.serialize()), "save restores exact visible and hidden state");
        for (int i = 0; i < 4 && !original.won && !original.lost; i++) {
            int x = original.playerX, y = original.playerY;
            if (x + 1 < GameState.WIDTH && original.tiles[y][x + 1] != GameState.WALL) x++;
            else if (y > 0 && original.tiles[y - 1][x] != GameState.WALL) y--;
            original.move(x, y);
            restored.move(x, y);
            check(original.serialize().equals(restored.serialize()), "resumed route must evolve identically");
        }
    }

    private static void invalidSavesAreRejected() {
        expectInvalidSave("not-a-save");
        expectInvalidSave("0");
        expectInvalidSave("１２");
        expectInvalidSave("00ff");
        String unknownKind = GameState.newRoute(5, 84L).serialize();
        expectInvalidSave(unknownKind.substring(0, unknownKind.length() - 2) + "02");
    }
    private static void expectInvalidSave(String value) {
        boolean rejected = false;
        try { GameState.deserialize(value); }
        catch (IllegalArgumentException expected) { rejected = true; }
        check(rejected, "corrupt save must fail loudly: " + value);
    }

    private static boolean reachable(GameState s) { return reachable(s, s.exitX, s.exitY); }
    private static int countCollectibles(GameState s) {
        int count = 0;
        for (int[] row : s.tiles) for (int tile : row) if (tile == GameState.COLLECTIBLE) count++;
        return count;
    }
    private static void sortLettersByX(int[] xs, int[] ys) {
        for (int i = 0; i < xs.length; i++) for (int j = i + 1; j < xs.length; j++) {
            if (xs[j] < xs[i]) {
                int x = xs[i]; xs[i] = xs[j]; xs[j] = x;
                int y = ys[i]; ys[i] = ys[j]; ys[j] = y;
            }
        }
    }
    private static int maxLettersOnMonotonicPath(GameState s) {
        int[][] best = new int[GameState.HEIGHT][GameState.WIDTH];
        for (int[] row : best) Arrays.fill(row, -1000);
        best[s.playerY][s.playerX] = 0;
        for (int y = s.playerY; y >= s.exitY; y--) for (int x = s.playerX; x <= s.exitX; x++) {
            if (s.tiles[y][x] == GameState.WALL || best[y][x] < 0) continue;
            int count = best[y][x] + (s.tiles[y][x] == GameState.COLLECTIBLE ? 1 : 0);
            if (x + 1 < GameState.WIDTH && s.tiles[y][x + 1] != GameState.WALL)
                best[y][x + 1] = Math.max(best[y][x + 1], count);
            if (y > 0 && s.tiles[y - 1][x] != GameState.WALL)
                best[y - 1][x] = Math.max(best[y - 1][x], count);
        }
        return best[s.exitY][s.exitX];
    }
    private static int countMonotonicPaths(GameState s) {
        int[][] ways = new int[GameState.HEIGHT][GameState.WIDTH];
        ways[s.playerY][s.playerX] = 1;
        for (int y = s.playerY; y >= s.exitY; y--) for (int x = s.playerX; x <= s.exitX; x++) {
            if (s.tiles[y][x] == GameState.WALL) continue;
            if (x + 1 < GameState.WIDTH && s.tiles[y][x + 1] != GameState.WALL)
                ways[y][x + 1] = Math.min(3, ways[y][x + 1] + ways[y][x]);
            if (y > 0 && s.tiles[y - 1][x] != GameState.WALL)
                ways[y - 1][x] = Math.min(3, ways[y - 1][x] + ways[y][x]);
        }
        return ways[s.exitY][s.exitX];
    }
    private static boolean reachable(GameState s, int tx, int ty) {
        boolean[][] seen = new boolean[GameState.HEIGHT][GameState.WIDTH];
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{s.playerX, s.playerY}); seen[s.playerY][s.playerX] = true;
        while (!q.isEmpty()) {
            int[] p = q.removeFirst(); if (p[0] == tx && p[1] == ty) return true;
            for (int[] d : new int[][]{{1,0},{-1,0},{0,1},{0,-1}}) {
                int x=p[0]+d[0], y=p[1]+d[1];
                if (x>=0 && x<GameState.WIDTH && y>=0 && y<GameState.HEIGHT && !seen[y][x] && s.tiles[y][x]!=GameState.WALL) {
                    seen[y][x]=true; q.addLast(new int[]{x,y});
                }
            }
        }
        return false;
    }
    private static ArrayDeque<int[]> path(GameState s, int tx, int ty) {
        ArrayDeque<int[]> result = new ArrayDeque<>();
        int[][] px = new int[GameState.HEIGHT][GameState.WIDTH], py = new int[GameState.HEIGHT][GameState.WIDTH];
        boolean[][] seen = new boolean[GameState.HEIGHT][GameState.WIDTH];
        ArrayDeque<int[]> q = new ArrayDeque<>(); q.add(new int[]{s.playerX,s.playerY}); seen[s.playerY][s.playerX]=true;
        while (!q.isEmpty()) {
            int[] p=q.removeFirst(); if (p[0]==tx&&p[1]==ty) break;
            for (int[] d:new int[][]{{1,0},{-1,0},{0,1},{0,-1}}) {
                int x=p[0]+d[0],y=p[1]+d[1];
                boolean prematureExit = x == s.exitX && y == s.exitY
                        && (s.collected < GameState.LETTERS_REQUIRED || tx != s.exitX || ty != s.exitY);
                if(x>=0&&x<GameState.WIDTH&&y>=0&&y<GameState.HEIGHT&&!seen[y][x]
                        &&s.tiles[y][x]!=GameState.WALL&&!prematureExit) {
                    seen[y][x]=true;px[y][x]=p[0];py[y][x]=p[1];q.addLast(new int[]{x,y});
                }
            }
        }
        check(seen[ty][tx], "test path exists to target");
        int x=tx,y=ty;
        while(x!=s.playerX||y!=s.playerY){result.addFirst(new int[]{x,y});int xx=px[y][x],yy=py[y][x];x=xx;y=yy;}
        return result;
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
