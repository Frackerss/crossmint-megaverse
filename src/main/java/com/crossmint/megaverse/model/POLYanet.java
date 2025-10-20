package com.crossmint.megaverse.model;

public class POLYanet extends AstralObject {

    public POLYanet(GalaxyCoordinate galaxyCoordinate) {
        super(galaxyCoordinate);
    }

    @Override
    public String endpoint() {
        return "polyanets";
    }

}