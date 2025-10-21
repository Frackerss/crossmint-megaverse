package com.crossmint.megaverse.domain;

public class POLYanet extends ComposeAstralObject<SOLoon> {

    public POLYanet(GalaxyCoordinate galaxyCoordinate) {
        super(galaxyCoordinate);
    }

    @Override
    protected void checkCosmicRules(SOLoon astralObject) {
        if (!getGalaxyCoordinate().near(astralObject.getGalaxyCoordinate())) {
            throw new UnsupportedOperationException("SOLoon can only be adjacent to a POLYanet "
                    + astralObject.getGalaxyCoordinate() + " " + getGalaxyCoordinate());
        }
    }

}
