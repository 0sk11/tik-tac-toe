package org.lld.game;

public interface check {
    boolean diagonal(int x,int y,char[][] board);
    boolean row(int x,int y,char[][] board);
    boolean column(int x,int y,char[][] board);
}
