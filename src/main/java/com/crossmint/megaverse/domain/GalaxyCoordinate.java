package com.crossmint.megaverse.domain;

public record GalaxyCoordinate(int row, int column) {

    public boolean near(GalaxyCoordinate other) {
        return Math.abs(row() - other.row()) <= 1
                && Math.abs(column() - other.column()) <= 1;
    }

}
