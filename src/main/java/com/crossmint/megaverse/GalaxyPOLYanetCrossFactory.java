package com.crossmint.megaverse;

import com.crossmint.megaverse.model.Galaxy;
import com.crossmint.megaverse.model.GalaxyCoordinate;
import com.crossmint.megaverse.model.POLYanet;

import java.util.stream.IntStream;

public class GalaxyPOLYanetCrossFactory implements GalaxyFactory {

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
}
