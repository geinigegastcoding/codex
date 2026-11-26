package com.veilshard.game;

import java.util.Arrays;

/** The complete deterministic ruleset. No Android, network or clock dependency. */
final class Game {
    enum Scene { INTRO, CAMP, FIGHT, VICTORY, DEFEAT, RELIC, ENDING }
    enum Action { STRIKE, SKILL, GUARD, FINISHER, POTION }

    static final String[] ZONES = {"SHALE VERGE", "AMBER VAULT", "FUNGAL DEEP", "HOLLOW MERIDIAN"};
    static final String[][] ENEMIES = {
            {"Shardling", "Rift Mauler", "Glass Leech", "The Faultjaw"},
            {"Copper Skitter", "Vault Brute", "Amber Drinker", "The Gilded Husk"},
            {"Spore Mite", "Root Colossus", "Pale Cantor", "The Rooted Choir"},
            {"Void Needle", "Meridian Guard", "Dusk Eater", "The Unlit Crown"}
    };
    static final String[] DISCIPLINES = {"RIP", "HEX", "WARD"};
    static final String[] TALENTS = {"EDGE", "HEART", "BASTION", "CRAFT", "INSTINCT", "HARVEST"};
    static final String[] TALENT_INFO = {"+2 strike and finisher damage", "+14 maximum health", "+3 guard strength", "+3 skill damage, +1 bleed", "Strikes restore +1 focus", "+4 health after each victory"};
    static final int[] TALENT_LIMITS = {5, 5, 5, 5, 1, 3};
    static final String[] RELICS = {"BLOOD GLASS", "IRON SEED", "MOTH SIGIL", "THORN HEART", "SUNKEN STAR", "QUICKENED CORE"};
    static final String[] RELIC_INFO = {"RIP inflicts +3 bleed", "+16 maximum health", "+5 skill damage", "Guard reflects 5 damage", "+7 healing after victory", "+1 starting focus"};
    static final int[][] RELIC_OFFERS = {{0,1,2}, {3,4,5}, {0,2,4}, {1,3,5}};

    Scene scene = Scene.INTRO;
    int stage, level = 1, xp, talentPoints, shards, health = 76, potions = 3;
    int discipline, defeats, kills;
    int[] talents = new int[6], relics = new int[6];
    int enemyKind, enemyHealth, enemyMax, enemyWard, enemyTurn, enemyBleed, enemyBleedTurns;
    int focus, shield, poison, poisonTurns;
    String log = "The sky went quiet. Four shards can wake it.";
    int lastXp, lastShards, levelsGained;

    int zone() { return stage < 24 ? stage / 6 : ((stage - 24) / 6) % 4; }
    int completedZone() { return Math.min(3, Math.max(0, (stage - 1) / 6)); }
    boolean bossForStage() { return stage < 24 && stage % 6 == 5; }
    int maxHealth() { return 76 + (level - 1) * 7 + talents[1] * 14 + relics[1] * 16; }
    int strikeDamage() { return 9 + (level - 1) * 2 + talents[0] * 2; }
    int guardPower() { return 10 + level + talents[2] * 3; }
    int skillPower() { return strikeDamage() + 4 + talents[3] * 3 + relics[2] * 5; }
    int xpNeeded() { return 30 + (level - 1) * 20; }
    int nextPotionCost() { return 12; }
    int restCost() { return 14; }
    int enemyAttack() { return 6 + stage + (bossForStage() ? 2 : 0); }
    String enemyName() { return ENEMIES[zone()][enemyKind]; }
    String objective() { return stage < 24 ? "HUNT " + (stage % 6 + 1) + " / 6" : "HUNT " + (stage - 23); }

    void enterCamp() {
        if (scene == Scene.INTRO || scene == Scene.DEFEAT || scene == Scene.ENDING) scene = Scene.CAMP;
    }

    void startFight() {
        if (scene != Scene.CAMP) return;
        enemyKind = bossForStage() ? 3 : stage % 3;
        enemyMax = 32 + stage * 4 + zone() * 3;
        if (enemyKind == 3) enemyMax = enemyMax * 8 / 5;
        enemyHealth = enemyMax;
        enemyWard = enemyTurn = enemyBleed = enemyBleedTurns = 0;
        focus = Math.min(5, 1 + relics[5]);
        shield = poison = poisonTurns = 0;
        log = "Read the intent. Choose your move.";
        scene = Scene.FIGHT;
    }

    String intent() {
        int cycle = enemyTurn % 3;
        int attack = enemyAttack();
        if (enemyKind == 0) {
            if (cycle == 0) return "LUNGE  ·  " + attack + " DAMAGE";
            if (cycle == 1) return "DOUBLE CUT  ·  " + ((attack + 1) / 2) + " × 2";
            return "BRACE  ·  " + (6 + stage / 2) + " WARD";
        }
        if (enemyKind == 1) {
            if (cycle == 0) return "WIND UP  ·  HEAVY HIT NEXT";
            if (cycle == 1) return "CRUSH  ·  " + (attack * 3 / 2) + " DAMAGE";
            return "SWIPE  ·  " + attack + " DAMAGE";
        }
        if (enemyKind == 2) {
            if (cycle == 0) return "VENOM  ·  " + Math.max(3, attack / 2) + " + POISON";
            if (cycle == 1) return "MEND  ·  HEALS " + (8 + stage / 2);
            return "RAY  ·  " + attack + " DAMAGE";
        }
        if (zone() == 0) {
            if (cycle == 0) return "ARMOR  ·  " + (10 + stage / 2) + " WARD";
            if (cycle == 1) return "CROWN STRIKE  ·  " + (attack * 3 / 2) + " DAMAGE";
            return "DRAIN  ·  " + attack + " + HEALS";
        }
        if (zone() == 1) {
            if (cycle == 0) return "TWIN FLAMES  ·  " + ((attack + 1) / 2) + " × 2";
            if (cycle == 1) return "TEMPER  ·  " + (10 + stage / 2) + " WARD";
            return "FORGE STRIKE  ·  " + (attack * 3 / 2) + " DAMAGE";
        }
        if (zone() == 2) {
            if (cycle == 0) return "SPORES  ·  " + Math.max(3, attack / 2) + " + POISON";
            if (cycle == 1) return "ROOT SWEEP  ·  " + attack + " DAMAGE";
            return "FEAST  ·  HEALS " + (10 + stage / 2) + " + WARD";
        }
        if (cycle == 0) return "SIPHON  ·  " + attack + " + DRAIN FOCUS";
        if (cycle == 1) return "ECLIPSE  ·  " + (10 + stage / 2) + " WARD";
        return "UNMAKE  ·  " + (attack * 3 / 2) + " DAMAGE";
    }

    boolean act(Action action) {
        if (scene != Scene.FIGHT) return false;
        int damage;
        switch (action) {
            case STRIKE:
                damage = hitEnemy(strikeDamage());
                focus = Math.min(5, focus + 1 + talents[4]);
                log = "Strike dealt " + damage + ". +" + (1 + talents[4]) + " focus.";
                break;
            case SKILL:
                if (focus < 2) { log = "Need 2 focus. Strike or guard to build it."; return false; }
                focus -= 2;
                if (discipline == 0) {
                    damage = hitEnemy(skillPower());
                    enemyBleed = 3 + talents[3] + relics[0] * 3;
                    enemyBleedTurns = 3;
                    log = "Rip dealt " + damage + ". Bleed " + enemyBleed + " for 3 turns.";
                } else if (discipline == 1) {
                    damage = hitEnemy(skillPower() + 5);
                    int drained = Math.min(2, enemyWard);
                    enemyWard -= drained;
                    focus = Math.min(5, focus + 1);
                    log = "Hex dealt " + damage + ". Recovered 1 focus.";
                } else {
                    damage = hitEnemy(skillPower() * 3 / 4);
                    shield = Math.max(shield, guardPower());
                    log = "Ward dealt " + damage + " and raised " + shield + " guard.";
                }
                break;
            case GUARD:
                shield = Math.max(shield, guardPower());
                focus = Math.min(5, focus + 1);
                log = "Guard " + shield + ". +1 focus.";
                break;
            case FINISHER:
                if (focus < 3) { log = "Need 3 focus for a finisher."; return false; }
                focus -= 3;
                damage = hitEnemy(strikeDamage() * 2 + 4);
                log = "Finisher dealt " + damage + ".";
                break;
            case POTION:
                if (potions < 1 || health >= maxHealth()) { log = potions < 1 ? "No potions left." : "Health is already full."; return false; }
                potions--;
                int healed = Math.min(maxHealth() - health, 30 + level * 2);
                health += healed;
                log = "Potion restored " + healed + " health.";
                break;
        }
        if (enemyHealth <= 0) { win(); return true; }
        if (enemyBleedTurns > 0) {
            int bled = Math.min(enemyHealth, enemyBleed);
            enemyHealth -= bled;
            enemyBleedTurns--;
            log += " Bleed " + bled + ".";
            if (enemyHealth <= 0) { win(); return true; }
        }
        enemyAct();
        if (enemyHealth <= 0 && health > 0) { win(); return true; }
        if (health > 0 && poisonTurns > 0) {
            int harm = Math.min(health, poison);
            health -= harm;
            poisonTurns--;
            log += " Poison " + harm + ".";
        }
        if (health <= 0) {
            health = maxHealth();
            potions = Math.max(2, potions);
            defeats++;
            scene = Scene.DEFEAT;
            log = "You escaped with your experience and shards.";
        }
        return true;
    }

    private int hitEnemy(int amount) {
        int absorbed = Math.min(enemyWard, amount);
        enemyWard -= absorbed;
        int dealt = Math.min(enemyHealth, amount - absorbed);
        enemyHealth -= dealt;
        return dealt;
    }

    private void enemyHit(int amount) {
        boolean guarded = shield > 0;
        int absorbed = Math.min(shield, amount);
        shield -= absorbed;
        int hurt = Math.min(health, amount - absorbed);
        health -= hurt;
        log += " You took " + hurt + ".";
        if (guarded && relics[3] > 0) {
            int reflected = hitEnemy(5 * relics[3]);
            log += " Reflected " + reflected + ".";
        }
    }

    private void enemyAct() {
        int cycle = enemyTurn % 3, attack = enemyAttack();
        if (enemyKind == 0) {
            if (cycle == 0) enemyHit(attack);
            else if (cycle == 1) { enemyHit((attack + 1) / 2); if (health > 0 && enemyHealth > 0) enemyHit((attack + 1) / 2); }
            else { enemyWard += 6 + stage / 2; log += " Enemy braced."; }
        } else if (enemyKind == 1) {
            if (cycle == 0) log += " Enemy winds up.";
            else enemyHit(cycle == 1 ? attack * 3 / 2 : attack);
        } else if (enemyKind == 2) {
            if (cycle == 0) { enemyHit(Math.max(3, attack / 2)); poison = 2 + stage / 8; poisonTurns = 2; log += " Poisoned."; }
            else if (cycle == 1) { enemyHealth = Math.min(enemyMax, enemyHealth + 8 + stage / 2); log += " Enemy mended."; }
            else enemyHit(attack);
        } else if (zone() == 0) {
            if (cycle == 0) { enemyWard += 10 + stage / 2; log += " Enemy armored up."; }
            else if (cycle == 1) enemyHit(attack * 3 / 2);
            else { enemyHit(attack); enemyHealth = Math.min(enemyMax, enemyHealth + attack / 2); log += " Enemy drained life."; }
        } else if (zone() == 1) {
            if (cycle == 0) { enemyHit((attack + 1) / 2); if (health > 0 && enemyHealth > 0) enemyHit((attack + 1) / 2); }
            else if (cycle == 1) { enemyWard += 10 + stage / 2; log += " Enemy tempered its armor."; }
            else enemyHit(attack * 3 / 2);
        } else if (zone() == 2) {
            if (cycle == 0) { enemyHit(Math.max(3, attack / 2)); poison = 2 + stage / 8; poisonTurns = 2; log += " Poisoned."; }
            else if (cycle == 1) enemyHit(attack);
            else { enemyHealth = Math.min(enemyMax, enemyHealth + 10 + stage / 2); enemyWard += 6 + stage / 2; log += " Enemy fed and grew ward."; }
        } else {
            if (cycle == 0) { enemyHit(attack); focus = Math.max(0, focus - 1); log += " Lost 1 focus."; }
            else if (cycle == 1) { enemyWard += 10 + stage / 2; log += " Enemy drew a veil of ward."; }
            else enemyHit(attack * 3 / 2);
        }
        enemyTurn++;
    }

    private void win() {
        boolean boss = enemyKind == 3;
        lastXp = 16 + stage * 2 + (boss ? 18 : 0);
        lastShards = 9 + stage / 2 + (boss ? 16 : 0);
        xp += lastXp;
        shards += lastShards;
        levelsGained = 0;
        while (level < 200 && xp >= xpNeeded()) {
            xp -= xpNeeded(); level++; levelsGained++;
            int allocated = talentPoints;
            for (int rank : talents) allocated += rank;
            int capacity = 0;
            for (int limit : TALENT_LIMITS) capacity += limit;
            if (allocated < capacity) talentPoints++;
            health += 7;
        }
        health = Math.min(maxHealth(), health + 8 + talents[5] * 4 + relics[4] * 7);
        kills++;
        stage++;
        scene = Scene.VICTORY;
        log = "The hush breaks. Your strength remains.";
    }

    void continueAfterVictory() {
        if (scene != Scene.VICTORY) return;
        scene = stage <= 24 && stage % 6 == 0 ? Scene.RELIC : Scene.CAMP;
    }

    boolean chooseRelic(int choice) {
        if (scene != Scene.RELIC || choice < 0 || choice > 2) return false;
        int index = RELIC_OFFERS[completedZone()][choice];
        relics[index]++;
        if (index == 1) health += 16;
        scene = stage == 24 ? Scene.ENDING : Scene.CAMP;
        return true;
    }

    boolean spendTalent(int index) {
        if (scene != Scene.CAMP || index < 0 || index >= talents.length || talentPoints <= 0 || talents[index] >= TALENT_LIMITS[index]) return false;
        talents[index]++; talentPoints--;
        if (index == 1) health += 14;
        return true;
    }

    boolean chooseDiscipline(int index) {
        if (scene != Scene.CAMP || index < 0 || index > 2 || index == discipline) return false;
        discipline = index;
        return true;
    }

    boolean buyPotion() {
        if (scene != Scene.CAMP || shards < nextPotionCost() || potions >= 3) return false;
        shards -= nextPotionCost(); potions++; return true;
    }

    boolean rest() {
        if (scene != Scene.CAMP || shards < restCost() || health >= maxHealth()) return false;
        shards -= restCost(); health = Math.min(maxHealth(), health + 36); return true;
    }

    void validate() {
        if (scene == null || stage < 0 || stage > 10000 || level < 1 || level > 200 || xp < 0 || talentPoints < 0 || shards < 0 || health < 1 || health > maxHealth() || potions < 0 || potions > 3 || discipline < 0 || discipline > 2 || talents.length != 6 || relics.length != 6) throw new IllegalArgumentException("Invalid player data");
        for (int i = 0; i < 6; i++) if (talents[i] < 0 || talents[i] > TALENT_LIMITS[i] || relics[i] < 0 || relics[i] > 4) throw new IllegalArgumentException("Invalid build data");
        if (scene == Scene.FIGHT && (enemyKind < 0 || enemyKind > 3 || enemyMax <= 0 || enemyHealth < 1 || enemyHealth > enemyMax || enemyWard < 0 || enemyTurn < 0 || focus < 0 || focus > 5 || shield < 0 || poison < 0 || poisonTurns < 0 || enemyBleed < 0 || enemyBleedTurns < 0)) throw new IllegalArgumentException("Invalid battle data");
        if (scene == Scene.RELIC && (stage < 6 || stage > 24 || stage % 6 != 0)) throw new IllegalArgumentException("Invalid relic choice");
        if (log == null || log.length() > 1000) throw new IllegalArgumentException("Invalid message");
    }
}
