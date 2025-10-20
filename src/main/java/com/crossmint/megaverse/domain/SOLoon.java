package com.crossmint.megaverse.domain;

import lombok.Getter;

@Getter
public class SOLoon extends AstralObject {

    private final SOLoonColor color;

    public SOLoon(GalaxyCoordinate galaxyCoordinate, SOLoonColor color) {
        super(galaxyCoordinate);
        this.color = color;
    }

}