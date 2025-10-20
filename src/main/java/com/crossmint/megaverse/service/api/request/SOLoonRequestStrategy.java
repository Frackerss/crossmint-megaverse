package com.crossmint.megaverse.service.api.request;

import com.crossmint.megaverse.domain.SOLoon;

public class SOLoonRequestStrategy extends AstralObjectRequestStrategy<SOLoon> {

    protected String extraJsonFields(SOLoon astralObject) {
        return ", \"color\": \"" + astralObject.getColor().name().toLowerCase() + "\"";
    }

}
