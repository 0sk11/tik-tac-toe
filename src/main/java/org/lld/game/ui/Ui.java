package org.lld.game.ui;

import lombok.Data;
import org.lld.game.board.Board;
import org.lld.game.player.Player;
@Data
public class Ui {
    Board board;

    public void gameSetup(){
        System.out.println("Welcome to tik-tak-toe CLI");
        System.out.println("Pick a N x N board");
    }

    public void startingMove(){
        System.out.println("Pick a Symbol to start the game [X/O]");
    }

    public void makeAMove(){
        System.out.println("Make a move,enter your move (row and column):");
    }

    public Ui(){
    }

    public void showBoard(){
        board.showBoard();
    }

    public void printDrawMessage(){
        System.out.println("--- Game drawn ---");
        showBoard();
    }

    public void printWinMessage(Player player) {
        System.out.printf("%s won%n",player.getSymbol());
        System.out.println("Final Board : ");
        showBoard();
    }
}
