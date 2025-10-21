package com.crossmint.megaverse.service.api.response;

import com.crossmint.megaverse.domain.*;
import com.crossmint.megaverse.exception.MegaverseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GalaxyResponseFactory {

    private final static ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private GalaxyResponseFactory() {
    }

    public static Galaxy parse(final String response) {

        List<List<String>> goalMap = goalResponseMap(response);

        int numRows = goalMap.size();
        int numCols = goalMap.get(0).size();

        Set<AstralObject> astralObjectSet = new HashSet<>();
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                String objectType = goalMap.get(i).get(j);
                if (objectType.equals("SPACE")) {
                    continue;
                }
                AstralObject astralObject = new AstralObjectResponseStrategy().toAstralObject(new GalaxyCoordinate(i, j), objectType);
                astralObjectSet.add(astralObject);
            }
        }
        return Galaxy.newInstance(new GalaxyCoordinate(numRows - 1, numCols - 1), astralObjectSet);
    }

    private static List<List<String>> goalResponseMap(final String response) {
        try {
            GoalResponse goalResponse = OBJECT_MAPPER.readValue(response, GoalResponse.class);
            return goalResponse.getGoal();
        } catch (JsonProcessingException e) {
            throw new MegaverseException("Error parsing response: " + response, e);
        }
    }

}
