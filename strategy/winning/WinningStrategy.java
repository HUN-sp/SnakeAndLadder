package com.gamedesign.strategy.winning;

import com.gamedesign.player.Player;

public interface WinningStrategy {
   boolean hasWon(Player player, int diceValue, int boardSize);
}
