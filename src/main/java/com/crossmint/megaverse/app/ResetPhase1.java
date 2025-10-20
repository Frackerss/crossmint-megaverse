package com.crossmint.megaverse.app;

import com.crossmint.megaverse.factory.GalaxyPOLYanetCrossFactory;
import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.printer.api.GalaxyApiClientPrinter;

public class ResetPhase1 {
    public static void main(String[] args) {

        Galaxy galaxy = GalaxyPOLYanetCrossFactory.getInstance().build();

        new GalaxyApiClientPrinter().reset(galaxy);
    }

}
