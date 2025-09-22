package com.gamedesign.strategy.winning;

import com.gamedesign.player.Player;

public class ExactThrowWinningStrategy implements WinningStrategy {
    @Override
    public boolean hasWon(Player player, int diceValue, int boardSize) {
        return player.getCurrentPosition() == boardSize;
    }
}
