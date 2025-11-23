package org.lld.game;

import org.lld.game.algorithm.WinChecker;
import org.lld.game.board.Board;
import org.lld.game.player.Player;
import org.lld.game.player.PlayerSymbol;
import org.lld.game.ui.Ui;

import java.util.Scanner;

public class Main {
    Player player1 = new Player();;
    Player player2 = new Player();;
    Board board;
    WinChecker winChecker;
    Ui ui;
    Player lastTurn;
    Scanner scanner = new Scanner(System.in);

    public void play(){
        ui = new Ui();
        ui.gameSetup();
        int n = scanner.nextInt();
        board = new Board(n);
        winChecker = new WinChecker(board);
        ui.setBoard(board);
        ui.startingMove();
        char firstMove = ' ';

        while(firstMove != 'O' && firstMove != 'X'){
            firstMove = scanner.next().toUpperCase().charAt(0);
            if(firstMove == 'O'){
                player1.setSymbol(PlayerSymbol.CIRCLE);
                player2.setSymbol(PlayerSymbol.CROSS);
            }else if(firstMove == 'X'){
                player1.setSymbol(PlayerSymbol.CROSS);
                player2.setSymbol(PlayerSymbol.CIRCLE);
            }
            lastTurn = player2;
        }

        while(true){
            ui.makeAMove();
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            try{
                board.checkValidity(x,y);
            }catch(Exception e){
                System.out.println(e.getMessage());
                System.out.println("please enter valid move : ");
                continue;
            }

            if(lastTurn == player2){
                if(board.playAMove(x,y,player1.getSymbol())){
                    ui.printDrawMessage();
                    return;
                }
                if(winChecker.checkWinner(x,y,player1.getSymbol())){
                    ui.printWinMessage(player1);
                    return;
                }
                lastTurn = player1;
                ui.showBoard();
            }else{
                if(board.playAMove(x,y,player2.getSymbol())){
                    ui.printDrawMessage();
                    return;
                }
                if(winChecker.checkWinner(x,y,player2.getSymbol())){
                    ui.printWinMessage(player2);
                    return;
                }
                lastTurn = player2;
                ui.showBoard();
            }
        }
    }
}
