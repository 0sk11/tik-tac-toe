package org.lld.game;

import java.util.Scanner;

public class Game {
    char board[][];
    char startingPlayer;
    char secondPlayer;
    int n;
    int movesCount;


    public void showSetUpUI(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Tic Tac Toe Game");
        System.out.print("Enter symbol for starting player (X/O): ");
        startingPlayer = scanner.next().toUpperCase().charAt(0);
        if(startingPlayer == 'X'){
            secondPlayer = 'O';
        }
        else{
            secondPlayer = 'X';
        }

        System.out.println("Please enter board size (n for n x n board): ");
        n = scanner.nextInt();
        board = new char[n][n];
    }

    public void play(){
        showSetUpUI();
        Scanner scanner = new Scanner(System.in);
        checkImpl checkObj = new checkImpl();
        char currentPlayer = startingPlayer;
        movesCount = 0;
        while(true){
            System.out.println("Current Board:");
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }
            System.out.println("Player " + currentPlayer + ", enter your move (row and column): ");
            int x = scanner.nextInt();
            int y = scanner.nextInt();

            if(x < 0 || x >= n || y < 0 || y >= n){
                System.out.println("Move out of bounds! Try again.");
                continue;
            }
            if(board[x][y] != '\u0000'){
                System.out.println("Invalid Move! Try again.");
                continue;
            }



            board[x][y] = currentPlayer;
            movesCount++;
            if(checkObj.row(x,y,board) || checkObj.column(x,y,board) || checkObj.diagonal(x,y,board)){
                System.out.println("Player " + currentPlayer + " wins!");
                break;
            }
            if(movesCount == n*n){
                System.out.println("It's a draw!");
                break;
            }
            currentPlayer = (currentPlayer == startingPlayer) ? secondPlayer : startingPlayer;
        }
        System.out.println("Final Board:");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++) {
                System.out.print(board[i][j] + " ");
            }
        }
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}
