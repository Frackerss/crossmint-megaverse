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
    public Galaxy build() {
        Galaxy galaxy = new Galaxy(new GalaxyCoordinate(10, 10));
        IntStream.rangeClosed(2, 8)
                .forEach(i -> {
                    galaxy.add(new POLYanet(new GalaxyCoordinate(i, i)));
                    galaxy.add(new POLYanet(new GalaxyCoordinate(i, 10 - i)));
                });
        return galaxy;
    }

    public static synchronized GalaxyFactory getInstance() {
        if(INSTANCE == null)
            INSTANCE = new GalaxyPOLYanetCrossFactory();
        return INSTANCE;
    }
}
