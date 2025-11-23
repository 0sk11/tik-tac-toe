package org.lld.game.board;

import lombok.Data;
import org.lld.game.player.PlayerSymbol;

@Data
public class Board {
    int n;
    char[][] board;
    int movesPlayed;

    public Board(int n){
        this.n = n;
        board = new char[n][n];
        movesPlayed = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j] = ' ';
            }
        }
    }

    public void checkValidity(int x,int y){
        if(x < 0 || x >= n || y < 0 || y >= n) throw new IllegalArgumentException("Invalid input out of bounds");
        if(board[x][y] != ' ') throw new IllegalArgumentException("Illegal move");
    }

    public boolean playAMove(int x,int y,PlayerSymbol symbol){
        board[x][y] = symbol.getSymbol();
        movesPlayed++;
        return movesPlayed == n * n;
    }

    public void showBoard(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(board[i][j] == ' '){
                    System.out.print("#" + " ");
                }else{
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
