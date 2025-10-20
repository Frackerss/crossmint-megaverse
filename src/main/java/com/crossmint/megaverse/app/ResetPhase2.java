package com.crossmint.megaverse.app;

import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.service.GalaxyFactory;
import com.crossmint.megaverse.service.api.GalaxyApiClientPrinter;

public class ResetPhase2 {
    public static void main(String[] args) {
        Galaxy galaxy = new GalaxyFactory().buildGoalApiGalaxy();

        new GalaxyApiClientPrinter().reset(galaxy);
    }

}
