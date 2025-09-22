package com.gamedesign.game;

import com.gamedesign.player.Player;
import com.gamedesign.strategy.winning.WinningStrategy;
import com.gamedesign.strategy.winning.ExactThrowWinningStrategy;

import java.util.Deque;
import java.util.LinkedList;

public class Game {
    private final Board board;
    private final Dice dice;
    private final Deque<Player> players;
    private GameStatus gameStatus;
    private WinningStrategy winningStrategy;

    public Game(Board board, Dice dice) {
        this.board = board;
        this.dice = dice;
        this.players = new LinkedList<>();
        this.gameStatus = GameStatus.NOT_STARTED;
        // Default winning strategy
        this.winningStrategy = new ExactThrowWinningStrategy();
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void setWinningStrategy(WinningStrategy winningStrategy) {
        this.winningStrategy = winningStrategy;
        System.out.println("Winning strategy changed to: " + winningStrategy.getClass().getSimpleName());
    }

    public void startGame() {
        if (players.size() < 2) {
            System.out.println("Need at least 2 players to start the game.");
            return;
        }
        this.gameStatus = GameStatus.RUNNING;
        System.out.println("Game Started!");

        while (gameStatus == GameStatus.RUNNING) {
            Player currentPlayer = findPlayerTurn();
            System.out.println("\n--- " + currentPlayer.getName() + "'s Turn ---");
            System.out.println("Current position: " + currentPlayer.getCurrentPosition());

            int diceValue = currentPlayer.rollDice(dice);
            makeMove(currentPlayer, diceValue);

            if (winningStrategy.hasWon(currentPlayer, diceValue, board.getSize() * board.getSize())) {
                System.out.println("\n" + currentPlayer.getName() + " has won the game!");
                gameStatus = GameStatus.FINISHED;
            }
        }
    }

    private Player findPlayerTurn() {
        Player player = players.removeFirst();
        players.addLast(player);
        return player;
    }

    private void makeMove(Player player, int diceValue) {
        int currentPosition = player.getCurrentPosition();
        int newPosition = currentPosition + diceValue;
        int boardSize = board.getSize() * board.getSize();

        // If the new position exceeds the board size, the player doesn't move,
        // unless a different winning strategy allows it.
        if (newPosition > boardSize) {
            System.out.println("Cannot move past the final square. Stay at " + currentPosition);
            return;
        }

        Cell cell = board.getCell(newPosition);
        if (cell.getJump() != null) {
            // It's a snake or a ladder
            String jumpType = cell.getJump().getStart() > cell.getJump().getEnd() ? "Snake" : "Ladder";
            System.out.println("Jump! Found a " + jumpType + " at " + newPosition);
            newPosition = cell.getJump().getEnd();
        }

        player.setCurrentPosition(newPosition);
        System.out.println(player.getName() + " moved to " + newPosition);
    }
}
