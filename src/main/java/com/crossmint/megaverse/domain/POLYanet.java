package com.crossmint.megaverse.domain;

public class POLYanet extends AstralObject {

    public POLYanet(GalaxyCoordinate galaxyCoordinate) {
        super(galaxyCoordinate);
    }

    @Override
    public String endpoint() {
        return "polyanets";
    }

}