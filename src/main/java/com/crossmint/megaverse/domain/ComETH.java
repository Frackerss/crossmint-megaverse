package com.crossmint.megaverse.domain;

import lombok.Getter;

@Getter
public class ComETH extends AstralObject {

    private final ComETHDirection direction;

    public ComETH(GalaxyCoordinate galaxyCoordinate, ComETHDirection direction) {
        super(galaxyCoordinate);
        this.direction = direction;
    }

}