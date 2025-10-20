package com.crossmint.megaverse.printer.api.request;

import com.crossmint.megaverse.domain.AstralObject;

public class AstralObjectRequestStrategy<A extends AstralObject> {

    public AstralObjectRequestStrategy() {
    }

    public String getEndpointPath(A astralObject) {
        return "/" + astralObject.getClass().getSimpleName().toLowerCase() + "s";
    }

    public String toJsonString(A astralObject, String candidateId) {
        return "{\"row\": " + astralObject.getGalaxyCoordinate().row()
                + ", \"column\": " + astralObject.getGalaxyCoordinate().column()
                + ", \"candidateId\": \"" + candidateId + "\""
                + extraJsonFields(astralObject)
                + "}";
    }

    protected String extraJsonFields(A astralObject) {
        return "";
    }

}
