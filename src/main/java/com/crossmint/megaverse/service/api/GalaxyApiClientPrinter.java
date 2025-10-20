package com.crossmint.megaverse.service.api;

import com.crossmint.megaverse.exception.MegaverseException;
import com.crossmint.megaverse.domain.*;
import com.crossmint.megaverse.service.GalaxyPrinter;
import com.crossmint.megaverse.service.api.request.RequestStrategyFactory;

public class GalaxyApiClientPrinter implements GalaxyPrinter {

    private final String BASE_URL;
    private final String candidateId;
    private final MegaverseAsyncDecoratorApiClient megaverseApiClient;

    public GalaxyApiClientPrinter() {
        this.megaverseApiClient = new MegaverseAsyncDecoratorApiClient(new MegaverseApiClient());
        this.candidateId = getEnvVariable("CANDIDATE_ID");
        this.BASE_URL = getEnvVariable("MEGAVERSE_API_URL");
    }

    private String getEnvVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new MegaverseException(name + " environment variable not set.");
        }
        return value;
    }

    public <A extends AstralObject> void generate(A astralObject) {
        execute("POST", astralObject);
    }

    public <A extends AstralObject> void delete(A astralObject) {
        execute("DELETE", astralObject);
    }


    private <A extends AstralObject> void execute(String action, A astralObject) {
        String endpoint = BASE_URL + RequestStrategyFactory.getEndpointPath(astralObject);
        String request = RequestStrategyFactory.toJsonString(astralObject, this.candidateId);
        megaverseApiClient.call(action, endpoint, request);
    }

    @Override
    public void print(Galaxy galaxy) {
        galaxy.getAstralObjects().forEach(this::generate);
        megaverseApiClient.shutdown();
    }

    @Override
    public void reset(Galaxy galaxy) {
        int finalRow = galaxy.getEndOfSpace().row();
        int finalColumn = galaxy.getEndOfSpace().column();

        for (int row = 0; row <= finalRow; row++) {
            for (int column = 0; column <= finalColumn; column++) {
                GalaxyCoordinate coordinate = new GalaxyCoordinate(row, column);
                delete(new POLYanet(coordinate));
                delete(new SOLoon(coordinate, SOLoonColor.BLUE));
                delete(new ComETH(coordinate, ComETHDirection.UP));
            }
        }
        megaverseApiClient.shutdown();
    }

}
