package com.crossmint.megaverse.domain;

import lombok.Getter;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

@Getter
public class Galaxy {

    private final GalaxyCoordinate endOfSpace;

    public Galaxy(GalaxyCoordinate endOfSpace) {
        this.endOfSpace = endOfSpace;
    }

    private final Set<AstralObject> astralObjects = new TreeSet<>(
            Comparator.comparing(AstralObject::getGalaxyCoordinate,
                    Comparator.comparingInt(GalaxyCoordinate::row)
                            .thenComparingInt(GalaxyCoordinate::column)));

    public void add(AstralObject astralObject) {
        astralObjects.add(astralObject);
    }

}
