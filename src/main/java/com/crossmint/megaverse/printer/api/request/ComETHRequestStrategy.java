package com.crossmint.megaverse.printer.api.request;

import com.crossmint.megaverse.domain.ComETH;

public class ComETHRequestStrategy extends AstralObjectRequestStrategy<ComETH> {

    protected String extraJsonFields(ComETH astralObject) {
        return ", \"direction\": \"" + astralObject.getDirection().name().toLowerCase() + "\"";
    }

}
