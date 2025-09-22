package com.gamedesign.strategy.bot;

import com.gamedesign.game.Dice;

public class EasyBotPlayingStrategy {
    public int rollDice(Dice dice) {
        return dice.roll();
    }
}
