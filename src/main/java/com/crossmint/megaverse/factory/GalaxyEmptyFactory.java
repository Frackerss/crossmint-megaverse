package com.crossmint.megaverse.factory;

import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.domain.GalaxyCoordinate;

public class GalaxyEmptyFactory implements GalaxyFactory {

    private static GalaxyEmptyFactory INSTANCE;

    private GalaxyEmptyFactory() {
    }

    public static synchronized GalaxyFactory getInstance() {
        if(INSTANCE == null)
            INSTANCE = new GalaxyEmptyFactory();
        return INSTANCE;
    }

    @Override
    public Galaxy build(int rowSize, int columnSize) {
        return new Galaxy(new GalaxyCoordinate(rowSize, columnSize));
    }
}
