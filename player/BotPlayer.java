package com.gamedesign.player;

import com.gamedesign.game.Dice;
import com.gamedesign.strategy.bot.BotPlayingStrategy;

public class BotPlayer extends Player {
    private final BotPlayingStrategy botPlayingStrategy;

    public BotPlayer(String name, BotPlayingStrategy botPlayingStrategy) {
        super(name);
        this.botPlayingStrategy = botPlayingStrategy;
    }

    @Override
    public int rollDice(Dice dice) {
        
        System.out.println(getName() + " is thinking...");
        try {
            Thread.sleep(1000); // Simulate bot thinking
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return botPlayingStrategy.rollDice(dice);
    }
}
