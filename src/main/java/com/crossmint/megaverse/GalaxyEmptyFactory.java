package com.crossmint.megaverse;

import com.crossmint.megaverse.model.Galaxy;
import com.crossmint.megaverse.model.GalaxyCoordinate;

public class GalaxyEmptyFactory implements GalaxyFactory {

    @Override
    public Galaxy build() {
        return new Galaxy(new GalaxyCoordinate(10, 10));
    }
}
