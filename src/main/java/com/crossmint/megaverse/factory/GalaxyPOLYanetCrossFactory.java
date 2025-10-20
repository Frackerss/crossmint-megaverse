package com.crossmint.megaverse.factory;

import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.domain.GalaxyCoordinate;
import com.crossmint.megaverse.domain.POLYanet;

import java.util.stream.IntStream;

public class GalaxyPOLYanetCrossFactory implements GalaxyFactory {

    private static GalaxyFactory INSTANCE;

    private GalaxyPOLYanetCrossFactory() {
    }

    @Override
    public Galaxy build(int rowSize, int columnSize) {
        Galaxy galaxy = new Galaxy(new GalaxyCoordinate(rowSize, columnSize));
        IntStream.rangeClosed(2, 8)
                .forEach(i -> {
                    galaxy.add(new POLYanet(new GalaxyCoordinate(i, i)));
                    galaxy.add(new POLYanet(new GalaxyCoordinate(i, rowSize - i)));
                });
        return galaxy;
    }

    public static synchronized GalaxyFactory getInstance() {
        if(INSTANCE == null)
            INSTANCE = new GalaxyPOLYanetCrossFactory();
        return INSTANCE;
    }
}
