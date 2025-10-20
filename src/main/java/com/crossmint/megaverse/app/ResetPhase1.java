package com.crossmint.megaverse.app;

import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.factory.GalaxyEmptyFactory;
import com.crossmint.megaverse.printer.api.GalaxyApiClientPrinter;

public class ResetPhase1 {
    public static void main(String[] args) {

        Galaxy galaxy = GalaxyEmptyFactory.getInstance().build(10, 10);

        new GalaxyApiClientPrinter().reset(galaxy);
    }

}
