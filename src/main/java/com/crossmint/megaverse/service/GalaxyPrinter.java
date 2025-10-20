package com.crossmint.megaverse.service;

import com.crossmint.megaverse.domain.Galaxy;

/**
 * Defines the contract for printing galaxies.
 */
public interface GalaxyPrinter {

    /**
     * Prints all the astral objects defined in the galaxy.
     * @param galaxy The galaxy to print.
     */
    void print(Galaxy galaxy);

    /**
     * Deletes all astral objects in the galaxy.
     * @param galaxy The galaxy to reset.
     */
    void reset(Galaxy galaxy);
}
