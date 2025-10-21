package com.crossmint.megaverse.domain;

import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

public abstract class ComposeAstralObject<A extends AstralObject> extends AstralObject {

    @Getter
    private final Set<A> composedAstralObjects = new HashSet<>();

    public ComposeAstralObject(GalaxyCoordinate galaxyCoordinate) {
        super(galaxyCoordinate);
    }

    public void add(A astralObject) {
        checkCosmicRules(astralObject);
        composedAstralObjects.add(astralObject);
    }

    /**
     * Checks if add the composition follow the cosmic rules.
     *
     * @param astralObject astral object to check
     */
    protected abstract void checkCosmicRules(A astralObject);

}
