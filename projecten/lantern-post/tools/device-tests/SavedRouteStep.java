package com.lanternpost.game;

/** Computes one expected state transition from an existing serialized game save. */
public final class SavedRouteStep {
    public static void main(String[] args) {
        if (args.length != 2) throw new IllegalArgumentException("usage: SavedRouteStep <save> <R|L|D|U|F>");
        GameState state = GameState.deserialize(args[0]);
        String action = args[1];
        boolean accepted;
        switch (action) {
            case "R": accepted = state.move(state.playerX + 1, state.playerY); break;
            case "L": accepted = state.move(state.playerX - 1, state.playerY); break;
            case "D": accepted = state.move(state.playerX, state.playerY + 1); break;
            case "U": accepted = state.move(state.playerX, state.playerY - 1); break;
            case "F": accepted = state.flare(); break;
            default: throw new IllegalArgumentException("unsupported action: " + action);
        }
        if (!accepted) throw new IllegalStateException("action rejected by GameState");
        System.out.println(state.serialize() + " x=" + state.playerX + " y=" + state.playerY
                + " turns=" + state.turns + " hearts=" + state.hearts + " letters=" + state.collected
                + " flares=" + state.flares + " won=" + state.won + " lost=" + state.lost);
    }
}
