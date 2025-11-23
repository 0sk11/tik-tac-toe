package org.lld.game.player;

import lombok.Getter;

@Getter
public enum PlayerSymbol {
    CIRCLE('O'),
    CROSS('X');

    private final char symbol;

    PlayerSymbol(char symbol) {
        this.symbol = symbol;
    }

    // Converts user input to correct enum
    public static PlayerSymbol fromChar(char ch) {
        ch = Character.toUpperCase(ch); // normalize O/o, X/x

        for (PlayerSymbol ps : values()) {
            if (ps.symbol == ch) {
                return ps;
            }
        }
        throw new IllegalArgumentException("Invalid symbol: " + ch);
    }
}
