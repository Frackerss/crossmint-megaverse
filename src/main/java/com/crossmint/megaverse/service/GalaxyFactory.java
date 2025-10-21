package com.crossmint.megaverse.service;

import com.crossmint.megaverse.domain.AstralObject;
import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.domain.GalaxyCoordinate;
import com.crossmint.megaverse.domain.POLYanet;
import com.crossmint.megaverse.service.api.GalaxyApiClientReader;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.IntStream;

public class GalaxyFactory {

    public Galaxy buildEmptyGalaxy(int rowSize, int columnSize) {
        return Galaxy.newInstance(new GalaxyCoordinate(rowSize, columnSize), new HashSet<>());
    }

    public Galaxy buildPOLYanetCrossed(int rowSize, int columnSize) {

        Set<AstralObject> astralObjectSet = new HashSet<>();
        IntStream.rangeClosed(2, 8)
                .forEach(i -> {
                    astralObjectSet.add(new POLYanet(new GalaxyCoordinate(i, i)));
                    astralObjectSet.add(new POLYanet(new GalaxyCoordinate(i, rowSize - i)));
                });
        return Galaxy.newInstance(new GalaxyCoordinate(rowSize, columnSize), astralObjectSet);
    }

    public Galaxy buildGoalApiGalaxy() {
        return new GalaxyApiClientReader().read();
    }

}
