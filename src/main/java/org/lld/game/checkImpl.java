package org.lld.game;

public class checkImpl implements check {
    private boolean checkDiagonalhelper(int x, int y, char[][] board) {
        int n = board.length;
        int m = board[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == j) {
                    if (board[i][j] != board[x][y]) {
                        return false;
                    }
                }
                if (i + j == 2) {
                    if (board[i][j] != board[x][y]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override
    public boolean diagonal(int x, int y, char[][] board) {
        return checkDiagonalhelper(x, y, board);
    }

    @Override
    public boolean row(int x,int y,char[][] board) {
        int n = board.length;
        int m = board[0].length;
        for(int i = 0;i<n;i++){
            if(board[x][i] != board[x][y]){
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean column(int x,int y, char[][] board) {
        int n = board.length;
        int m = board[0].length;
        for(int i = 0;i<m;i++){
            if(board[i][y] != board[x][y]){
                return false;
            }
        }
        return true;
    }
}
