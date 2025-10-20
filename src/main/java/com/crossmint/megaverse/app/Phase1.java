package com.crossmint.megaverse.app;

import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.factory.GalaxyBuilder;
import com.crossmint.megaverse.service.api.GalaxyApiClientPrinter;

public class Phase1 {
    public static void main(String[] args) {

        Galaxy galaxy = new GalaxyBuilder().buildPOLYanetCrossed(10, 10);

        new GalaxyApiClientPrinter().print(galaxy);
    }

}
