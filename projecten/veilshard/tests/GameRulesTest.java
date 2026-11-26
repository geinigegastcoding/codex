package com.veilshard.game;

/** Host-side rules checks; runnable without Android or any network service. */
public final class GameRulesTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void testIntentAndResources() {
        Game g = new Game(); g.enterCamp(); g.startFight();
        int hp = g.health, foe = g.enemyHealth;
        check(g.intent().contains("LUNGE"), "The first enemy must announce its attack.");
        check(!g.act(Game.Action.FINISHER), "A finisher must require enough focus.");
        check(g.enemyTurn == 0 && g.health == hp && g.enemyHealth == foe, "A rejected action must not cost the player a turn.");
        check(g.act(Game.Action.STRIKE), "A strike should be usable.");
        check(g.focus == 2 && g.enemyTurn == 1, "Striking should build focus and advance one enemy intent.");
        g.act(Game.Action.SKILL);
        check(g.enemyBleed > 0 && g.enemyBleedTurns == 2, "Rip must apply and immediately tick bleed.");
        g.validate();
    }

    private static void testGuardAndDefeat() {
        Game g = new Game(); g.enterCamp(); g.startFight();
        int hp = g.health;
        g.act(Game.Action.GUARD);
        check(g.health == hp && g.shield < g.guardPower(), "Guard must absorb the announced hit.");
        g.health = 1; g.shield = 0; g.xp = 7; g.shards = 11; g.potions = 0;
        g.enemyTurn = 0;
        g.act(Game.Action.STRIKE);
        check(g.scene == Game.Scene.DEFEAT && g.health == g.maxHealth(), "A defeat must restore health for another attempt.");
        check(g.xp == 7 && g.shards == 11 && g.stage == 0 && g.potions >= 2, "A defeat must preserve progress and prevent a potion softlock.");
        g.validate();
    }

    private static void testDecisionsMatter() {
        Game careless = new Game(); careless.enterCamp(); careless.stage = 1; careless.startFight();
        careless.enemyTurn = 1; careless.health = 8;
        careless.act(Game.Action.STRIKE);
        check(careless.scene == Game.Scene.DEFEAT, "Ignoring a telegraphed crush at low health must be dangerous.");
        Game prepared = new Game(); prepared.enterCamp(); prepared.stage = 1; prepared.startFight();
        prepared.enemyTurn = 1; prepared.health = 8;
        prepared.act(Game.Action.GUARD);
        check(prepared.scene == Game.Scene.FIGHT && prepared.health > 0, "Guarding the same telegraphed crush must prevent defeat.");

        Game[] builds = new Game[3];
        for (int i = 0; i < builds.length; i++) {
            builds[i] = new Game(); builds[i].enterCamp(); builds[i].chooseDiscipline(i);
            builds[i].startFight(); builds[i].focus = 2; builds[i].act(Game.Action.SKILL);
        }
        check(builds[0].enemyBleedTurns > 0, "Rip must produce ongoing damage.");
        check(builds[1].focus == 1 && builds[1].enemyHealth < builds[2].enemyHealth, "Hex must trade defense for direct pressure and retained focus.");
        check(builds[2].shield > 0 && builds[2].health == builds[2].maxHealth(), "Ward must protect against the next hit.");
    }

    private static void testBossChoice() {
        Game g = new Game(); g.enterCamp(); g.stage = 5; g.startFight();
        check(g.enemyKind == 3, "Every sixth story hunt must be a guardian.");
        g.enemyHealth = 1; g.act(Game.Action.STRIKE);
        check(g.scene == Game.Scene.VICTORY && g.stage == 6 && g.lastXp > 0, "A guardian kill must award permanent progression.");
        g.continueAfterVictory();
        check(g.scene == Game.Scene.RELIC, "A guardian must offer a permanent relic.");
        check(g.chooseRelic(2) && g.relics[2] == 1 && g.scene == Game.Scene.CAMP, "The chosen relic must persist into the next region.");
        g.validate();
    }

    private static void testDistinctGuardianTelegraphs() {
        String[][] expected = {{"ARMOR", "CROWN STRIKE", "DRAIN"}, {"TWIN FLAMES", "TEMPER", "FORGE STRIKE"},
                {"SPORES", "ROOT SWEEP", "FEAST"}, {"SIPHON", "ECLIPSE", "UNMAKE"}};
        for (int zone = 0; zone < 4; zone++) {
            Game g = new Game(); g.enterCamp(); g.stage = zone * 6 + 5; g.level = 50; g.health = g.maxHealth(); g.startFight();
            for (int turn = 0; turn < 3; turn++) {
                check(g.intent().contains(expected[zone][turn]), "Guardian " + zone + " must announce its distinct move " + turn);
                g.act(Game.Action.GUARD);
                check(g.scene == Game.Scene.FIGHT, "The guardian telegraph test must remain in battle.");
            }
            g.validate();
        }
    }

    private static void testTalentCapacity() {
        Game g = new Game(); g.enterCamp(); g.level = 24;
        System.arraycopy(Game.TALENT_LIMITS, 0, g.talents, 0, g.talents.length);
        g.health = g.maxHealth(); g.xp = g.xpNeeded() - 1; g.startFight(); g.enemyHealth = 1;
        g.act(Game.Action.STRIKE);
        check(g.level == 25 && g.talentPoints == 0, "A maxed build must not accumulate unspendable talent points.");
        g.validate();
    }

    private static void campaign(int discipline) {
        Game g = new Game(); g.enterCamp(); g.chooseDiscipline(discipline);
        int turns = 0, retriesAtStage = 0, previousStage = 0;
        while (g.stage < 24 && turns < 6000) {
            if (g.scene == Game.Scene.CAMP) {
                if (g.stage != previousStage) { retriesAtStage = 0; previousStage = g.stage; }
                while (g.talentPoints > 0) {
                    int[] priorities = discipline == 2 ? new int[]{1,0,2,3,4,5} : new int[]{0,1,3,4,2,5};
                    boolean spent = false;
                    for (int index : priorities) if (g.talents[index] < Math.min(Game.TALENT_LIMITS[index], index == 4 ? 1 : 2)) { g.spendTalent(index); spent = true; break; }
                    if (!spent) for (int index : priorities) if (g.spendTalent(index)) { spent = true; break; }
                    check(spent, "Talent points must remain spendable.");
                }
                while (g.health < g.maxHealth() * 0.7 && g.shards >= g.restCost()) g.rest();
                while (g.potions < 3 && g.shards >= g.nextPotionCost()) g.buyPotion();
                g.startFight();
            } else if (g.scene == Game.Scene.FIGHT) {
                if ((g.intent().contains("CRUSH") || g.intent().contains("CROWN STRIKE") || g.intent().contains("FORGE STRIKE") || g.intent().contains("UNMAKE")) && g.shield < g.enemyAttack()) g.act(discipline == 2 && g.focus >= 2 ? Game.Action.SKILL : Game.Action.GUARD);
                else if (g.health <= g.maxHealth() * .48 && g.potions > 0) g.act(Game.Action.POTION);
                else if (g.focus >= 3 && g.enemyHealth <= g.strikeDamage() * 2 + 4) g.act(Game.Action.FINISHER);
                else if (g.focus >= 2) g.act(Game.Action.SKILL);
                else g.act(Game.Action.STRIKE);
                turns++;
            } else if (g.scene == Game.Scene.DEFEAT) {
                retriesAtStage++; check(retriesAtStage < 16, "A reasonable strategy became trapped at hunt " + g.stage + " with discipline " + discipline);
                g.enterCamp();
            } else if (g.scene == Game.Scene.VICTORY) g.continueAfterVictory();
            else if (g.scene == Game.Scene.RELIC) g.chooseRelic(discipline == 2 ? 1 : 2);
            else if (g.scene == Game.Scene.ENDING) g.enterCamp();
            g.validate();
        }
        check(g.stage == 24, "A reasonable strategy should finish the 24-hunt story.");
        System.out.println(Game.DISCIPLINES[discipline] + ": " + turns + " turns, " + g.defeats + " defeats, level " + g.level);
    }

    public static void main(String[] args) {
        testIntentAndResources(); testGuardAndDefeat(); testDecisionsMatter(); testBossChoice(); testDistinctGuardianTelegraphs(); testTalentCapacity();
        for (int i = 0; i < 3; i++) campaign(i);
        System.out.println("All rules checks passed.");
    }
}
