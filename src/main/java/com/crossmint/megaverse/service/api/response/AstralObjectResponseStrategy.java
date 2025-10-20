package com.crossmint.megaverse.service.api.response;

import com.crossmint.megaverse.domain.*;
import com.crossmint.megaverse.exception.MegaverseApiClientException;

public class AstralObjectResponseStrategy {

    public AstralObjectResponseStrategy() {
    }

    public AstralObject toAstralObject(GalaxyCoordinate coordinate, String text) {
        return switch (text) {
            case "POLYANET" -> new POLYanet(coordinate);
            case "WHITE_SOLOON" -> new SOLoon(coordinate, SOLoonColor.WHITE);
            case "BLUE_SOLOON" -> new SOLoon(coordinate, SOLoonColor.BLUE);
            case "PURPLE_SOLOON" -> new SOLoon(coordinate, SOLoonColor.PURPLE);
            case "RED_SOLOON" -> new SOLoon(coordinate, SOLoonColor.RED);
            case "UP_COMETH" -> new ComETH(coordinate, ComETHDirection.UP);
            case "DOWN_COMETH" -> new ComETH(coordinate, ComETHDirection.DOWN);
            case "LEFT_COMETH" -> new ComETH(coordinate, ComETHDirection.LEFT);
            case "RIGHT_COMETH" -> new ComETH(coordinate, ComETHDirection.RIGHT);
            default -> throw new MegaverseApiClientException(
                    "Unknown astral object type: " + text + ", coordinate: " + coordinate);
        };
    }
}
