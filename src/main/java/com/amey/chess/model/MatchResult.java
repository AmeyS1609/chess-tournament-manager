package com.amey.chess.model;

public enum MatchResult {
    WHITE_WIN("1-0"),
    BLACK_WIN("0-1"),
    DRAW("0.5-0.5"),
    PENDING("-"),
    WHITE_FORFEIT_WIN("+-"),
    BLACK_FORFEIT_WIN("-+"),
    DOUBLE_FORFEIT("--");

    private final String notation;
    MatchResult(String notation) {
        this.notation=notation;
    }
    public String getNotation() {
        return this.notation;
    }
}

