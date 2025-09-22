package com.gamedesign.player;

import com.gamedesign.game.Dice;

public abstract class Player {
    private final String id;
    private final String name;
    private int currentPosition;

    public Player(String name) {
        this.id = java.util.UUID.randomUUID().toString();
        this.name = name;
        this.currentPosition = 0;
    }

    public abstract int rollDice(Dice dice);

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }
}
