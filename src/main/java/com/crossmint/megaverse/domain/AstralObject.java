package com.crossmint.megaverse.domain;

import lombok.Getter;

public abstract class AstralObject {

    @Getter
    private final GalaxyCoordinate galaxyCoordinate;

    public AstralObject(GalaxyCoordinate galaxyCoordinate) {
        this.galaxyCoordinate = galaxyCoordinate;
    }

    public abstract String endpoint();
}
