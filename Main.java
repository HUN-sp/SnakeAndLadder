package com.gamedesign;

import com.gamedesign.game.Board;
import com.gamedesign.game.Dice;
import com.gamedesign.game.Game;
import com.gamedesign.game.jump.Ladder;
import com.gamedesign.game.jump.Snake;
import com.gamedesign.player.BotPlayer;
import com.gamedesign.player.HumanPlayer;
import com.gamedesign.player.Player;
import com.gamedesign.strategy.bot.BotPlayingStrategy;
import com.gamedesign.strategy.winning.GreaterThanOrEqualWinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Snakes and Ladders!");

        //Configuring  the Board
        int boardSize = 10; 
        List<Snake> snakes = List.of(
            new Snake(99, 5),
            new Snake(70, 51),
            new Snake(45, 24),
            new Snake(29, 8)
        );
        List<Ladder> ladders = List.of(
            new Ladder(4, 25),
            new Ladder(13, 53),
            new Ladder(33, 69),
            new Ladder(60, 81)
        );
        
        Board board = new Board(boardSize, snakes, ladders);

        //Configuring the Dice
        Dice dice = new Dice(1, 6); // 1 die, 6 faces

        
        Game game = new Game(board, dice);

        Player human1 = new HumanPlayer("Vinay");
        Player human2 = new HumanPlayer("Pranav");
        
        // Player bot1 = new BotPlayer("Bot-Easy", new EasyBotPlayingStrategy());
        
        game.addPlayer(human1);
        game.addPlayer(human2);
        

        game.startGame();
    }
}
