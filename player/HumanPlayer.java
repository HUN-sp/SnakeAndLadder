package com.gamedesign.player;

import com.gamedesign.game.Dice;

import java.util.Scanner;

public class HumanPlayer extends Player {

    public HumanPlayer(String name) {
        super(name);
    }

    @Override
    public int rollDice(Dice dice) {
        System.out.print("Press Enter to roll the dice...");
        
        try {
            System.in.read(new byte[2]);
        } catch (Exception e) {
            // ignore
        }
        return dice.roll();
    }
}
