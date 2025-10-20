package com.crossmint.megaverse.factory;

import com.crossmint.megaverse.domain.Galaxy;

public interface GalaxyFactory {

    Galaxy build(int rowSize, int columnSize);
}
