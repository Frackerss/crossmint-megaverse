package com.crossmint.megaverse.factory;

import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.domain.GalaxyCoordinate;
import com.crossmint.megaverse.domain.POLYanet;
import com.crossmint.megaverse.service.api.GalaxyApiClientReader;

import java.util.stream.IntStream;

public class GalaxyBuilder {

    public Galaxy buildEmptyGalaxy(int rowSize, int columnSize) {
        return new Galaxy(new GalaxyCoordinate(rowSize, columnSize));
    }

    public Galaxy buildPOLYanetCrossed(int rowSize, int columnSize) {
        Galaxy galaxy = new Galaxy(new GalaxyCoordinate(rowSize, columnSize));
        IntStream.rangeClosed(2, 8)
                .forEach(i -> {
                    galaxy.add(new POLYanet(new GalaxyCoordinate(i, i)));
                    galaxy.add(new POLYanet(new GalaxyCoordinate(i, rowSize - i)));
                });
        return galaxy;
    }

    public Galaxy buildGoalApiGalaxy() {
        return new GalaxyApiClientReader().read();
    }

}
