package com.crossmint.megaverse.printer.api;

import com.crossmint.megaverse.client.MegaverseException;
import com.crossmint.megaverse.domain.AstralObject;
import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.domain.GalaxyCoordinate;
import com.crossmint.megaverse.domain.POLYanet;
import com.crossmint.megaverse.printer.GalaxyPrinter;
import com.crossmint.megaverse.printer.api.dto.AstralObjectRequest;

public class GalaxyApiClientPrinter implements GalaxyPrinter {

    private final String BASE_URL;
    private final String candidateId;
    private final MegaverseApiClient megaverseApiClient;

    public GalaxyApiClientPrinter() {
        this.megaverseApiClient = new MegaverseApiClient();
        this.candidateId = System.getenv("CANDIDATE_ID");
        if (this.candidateId == null || this.candidateId.isBlank()) {
            throw new MegaverseException("CANDIDATE_ID environment variable not set.");
        }
        this.BASE_URL = System.getenv("MEGAVERSE_API_URL");
        if (this.BASE_URL == null || this.BASE_URL.isBlank()) {
            throw new MegaverseException("MEGAVERSE_API_URL environment variable not set.");
        }
    }

    public void generate(AstralObject object) {
        execute("POST", object);
    }

    public void delete(AstralObject object) {
        execute("DELETE", object);
    }


    private void execute(String action, AstralObject object) {
        String endpoint = BASE_URL + "/" + object.endpoint();
        AstralObjectRequest requestDto = new AstralObjectRequest(
                object,
                this.candidateId);
        megaverseApiClient.call(action, endpoint, requestDto.toJson());
    }

    @Override
    public void print(Galaxy galaxy) {
        galaxy.getAstralObjects().forEach(this::generate);
    }

    @Override
    public void reset(Galaxy galaxy) {
        int finalRow = galaxy.getEndOfSpace().row();
        int finalColumn = galaxy.getEndOfSpace().column();

        for (int row = 0; row <= finalRow; row++) {
            for (int column = 0; column <= finalColumn; column++) {
                delete(new POLYanet(new GalaxyCoordinate(row, column)));
            }
        }
    }

}
