package com.gamedesign.strategy.winning;

import com.gamedesign.player.Player;

public class GreaterThanOrEqualWinningStrategy implements WinningStrategy {
    @Override
    public boolean hasWon(Player player, int diceValue, int boardSize) {
        int finalPosition = player.getCurrentPosition();
        
        return finalPosition == boardSize;
    }
}
