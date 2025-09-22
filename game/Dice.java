package com.gamedesign.game;

import java.util.concurrent.ThreadLocalRandom;

public class Dice {
    private final int numberOfDice;
    private final int maxNumber;

    
    public Dice(int numberOfDice, int sidesPerDie) {
        this.numberOfDice = numberOfDice;
        this.maxNumber = sidesPerDie;
    }

    public int roll() {
        int total = 0;
        for (int i = 0; i < numberOfDice; i++) {
            total += ThreadLocalRandom.current().nextInt(1, maxNumber + 1);
        }
        System.out.println("Dice rolled: " + total);
        return total;
    }
}
