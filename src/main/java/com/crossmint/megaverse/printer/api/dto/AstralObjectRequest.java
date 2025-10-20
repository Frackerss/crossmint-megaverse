package com.crossmint.megaverse.printer.api.dto;

import com.crossmint.megaverse.domain.AstralObject;
import lombok.Data;

@Data
public class AstralObjectRequest {

    private final AstralObject astralObject;
    private final String candidateId;


    public String toJson() {
        return "{\"row\": " + astralObject.getGalaxyCoordinate().row()
                + ", \"column\": " + astralObject.getGalaxyCoordinate().column()
                + ", \"candidateId\": \"" + candidateId + "\"}";
    }
}
