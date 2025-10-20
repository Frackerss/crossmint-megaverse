package com.crossmint.megaverse.printer.api.request;

import com.crossmint.megaverse.domain.AstralObject;
import com.crossmint.megaverse.domain.ComETH;
import com.crossmint.megaverse.domain.POLYanet;
import com.crossmint.megaverse.domain.SOLoon;

import java.util.Map;

public class RequestStrategyFactory {

    private final static Map<Class<? extends AstralObject>, AstralObjectRequestStrategy>
            ASTRAL_OBJECT_REQUEST_STRATEGY_MAP = Map.of(
            SOLoon.class, new SOLoonRequestStrategy(),
            ComETH.class, new ComETHRequestStrategy()
    );

    private static final AstralObjectRequestStrategy<AstralObject> DEFAULT_STRATEGY = new AstralObjectRequestStrategy<>();

    private RequestStrategyFactory() {
    }

    private static <A extends AstralObject> AstralObjectRequestStrategy<A> getStrategy(A astralObject) {
        return ASTRAL_OBJECT_REQUEST_STRATEGY_MAP
                .getOrDefault(astralObject.getClass(), DEFAULT_STRATEGY);
    }

    public static <A extends AstralObject> String toJsonString(A astralObject, String candidateId) {
        return getStrategy(astralObject).toJsonString(astralObject, candidateId);
    }

    public static <A extends AstralObject> String getEndpointPath(A astralObject) {
        return getStrategy(astralObject).getEndpointPath(astralObject);
    }

}
