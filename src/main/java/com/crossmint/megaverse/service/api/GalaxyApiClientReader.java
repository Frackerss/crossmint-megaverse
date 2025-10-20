package com.crossmint.megaverse.service.api;

import com.crossmint.megaverse.domain.Galaxy;
import com.crossmint.megaverse.exception.MegaverseException;
import com.crossmint.megaverse.service.GalaxyReader;
import com.crossmint.megaverse.service.api.response.GalaxyResponseFactory;

/**
 * Defines the contract for reading galaxies.
 */
public class GalaxyApiClientReader implements GalaxyReader {

    private final String BASE_URL;
    private final String candidateId;
    private final MegaverseApiClient megaverseApiClient;

    public GalaxyApiClientReader() {
        this.megaverseApiClient = new MegaverseApiClient();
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


    @Override
    public Galaxy read() {
        String endpoint = BASE_URL + "/map/" + candidateId + "/goal";
        String response = megaverseApiClient.call("GET", endpoint, "");
        return GalaxyResponseFactory.parse(response);
    }
}
