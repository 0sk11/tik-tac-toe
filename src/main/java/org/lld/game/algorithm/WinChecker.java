package org.lld.game.algorithm;

import org.lld.game.board.Board;
import org.lld.game.player.PlayerSymbol;

public class WinChecker {
    Board board;
    int n;

    public WinChecker(Board board){
        this.board = board;
        n = board.getBoard().length;
    }

    public boolean checkWinner(int x, int y, PlayerSymbol symbol) {

        char target = symbol.getSymbol();
        char[][] b = board.getBoard();

        // 1. Check row
        boolean rowWin = true;
        for (int j = 0; j < n; j++) {
            if (b[x][j] != target) {
                rowWin = false;
                break;
            }
        }

        // 2. Check column
        boolean colWin = true;
        for (int i = 0; i < n; i++) {
            if (b[i][y] != target) {
                colWin = false;
                break;
            }
        }

        // 3. Check main diagonal (top-left → bottom-right)
        boolean diagWin = true;
        if (x == y) { // only check if move lies on this diagonal
            for (int i = 0; i < n; i++) {
                if (b[i][i] != target) {
                    diagWin = false;
                    break;
                }
            }
        } else {
            diagWin = false;
        }

        // 4. Check anti-diagonal (top-right → bottom-left)
        boolean antiDiagWin = true;
        if (x + y == n - 1) { // only check if move lies on this diagonal
            for (int i = 0; i < n; i++) {
                if (b[i][n - 1 - i] != target) {
                    antiDiagWin = false;
                    break;
                }
            }
        } else {
            antiDiagWin = false;
        }

        return rowWin || colWin || diagWin || antiDiagWin;
    }

}
