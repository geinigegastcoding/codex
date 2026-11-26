package com.lanternpost.game;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

/** Finds a shortest winning action sequence from an already serialized live save. */
public final class SavedRouteSolver {
    private static final int MAX_STATES = 80000;
    private static final int MAX_DEPTH = 90;
    private static final int[] DX = {1, -1, 0, 0, 0};
    private static final int[] DY = {0, 0, 1, -1, 0};
    private static final char[] MOVE = {'R', 'L', 'D', 'U', 'W'};

    private static final class Node {
        final GameState state;
        final Node parent;
        final char action;
        final int depth;
        Node(GameState state, Node parent, char action, int depth) {
            this.state = state; this.parent = parent; this.action = action; this.depth = depth;
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) throw new IllegalArgumentException("usage: SavedRouteSolver <serialized-save-hex>");
        GameState initial = GameState.deserialize(args[0]);
        ArrayDeque<Node> queue = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();
        queue.add(new Node(initial, null, 'S', 0));
        seen.add(initial.serialize());
        int visited = 0;
        Node goal = null;
        while (!queue.isEmpty() && visited < MAX_STATES) {
            Node current = queue.removeFirst();
            visited++;
            if (current.state.won) { goal = current; break; }
            if (current.state.lost || current.depth >= MAX_DEPTH) continue;
            for (int i = 0; i < DX.length; i++) {
                GameState next = GameState.deserialize(current.state.serialize());
                if (next.move(next.playerX + DX[i], next.playerY + DY[i])) add(next, current, MOVE[i], queue, seen);
            }
            GameState flare = GameState.deserialize(current.state.serialize());
            if (flare.flare()) add(flare, current, 'F', queue, seen);
        }
        if (goal == null) throw new IllegalStateException("No winning path; visited=" + visited + " queue=" + queue.size());
        StringBuilder actions = new StringBuilder();
        for (Node node = goal; node.parent != null; node = node.parent) actions.append(node.action);
        actions.reverse();
        GameState state = initial;
        System.out.println("META route=" + state.route + " start=" + state.playerX + "," + state.playerY
                + " hearts=" + state.hearts + " collected=" + state.collected + " turns=" + state.turns
                + " visited=" + visited + " actions=" + actions);
        for (int i = 0; i < actions.length(); i++) {
            char action = actions.charAt(i);
            if (action == 'F') state.flare();
            else {
                int index = "RLDUW".indexOf(action);
                state.move(state.playerX + DX[index], state.playerY + DY[index]);
            }
            System.out.println("STEP " + (i + 1) + " " + action + " save=" + state.serialize()
                    + " x=" + state.playerX + " y=" + state.playerY + " hearts=" + state.hearts
                    + " letters=" + state.collected + " flares=" + state.flares + " turns=" + state.turns
                    + " won=" + state.won + " lost=" + state.lost);
        }
    }

    private static void add(GameState state, Node parent, char action, ArrayDeque<Node> queue, Set<String> seen) {
        if (seen.add(state.serialize())) queue.addLast(new Node(state, parent, action, parent.depth + 1));
    }
}
