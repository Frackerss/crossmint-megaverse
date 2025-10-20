package com.crossmint.megaverse;

import com.crossmint.megaverse.model.Galaxy;
import com.crossmint.megaverse.printer.rest.GalaxyRestClientPrinter;

public class Phase1 {
    public static void main(String[] args) {

        Galaxy galaxy = new GalaxyPOLYanetCrossFactory().build();

        new GalaxyRestClientPrinter().print(galaxy);
    }

}
