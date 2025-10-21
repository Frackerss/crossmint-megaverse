package com.crossmint.megaverse.domain;

import lombok.Getter;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Getter
public class Galaxy {

    private final GalaxyCoordinate endOfSpace;
    private final Map<GalaxyCoordinate, AstralObject> astralObjects;


    private Galaxy(GalaxyCoordinate endOfSpace, Map<GalaxyCoordinate, AstralObject> astralObjects) {
        this.endOfSpace = endOfSpace;
        this.astralObjects = astralObjects;
    }

    public static Galaxy newInstance(GalaxyCoordinate endOfSpace, Collection<AstralObject> astralObjects) {
        Map<GalaxyCoordinate, AstralObject> astralObjectsMap = astralObjects
                .stream()
                .collect(Collectors.toMap(AstralObject::getGalaxyCoordinate,
                        Function.identity(),
                        (o1, o2) -> o2)); // Handle duplicates, keeping the last one
        Galaxy galaxy = new Galaxy(endOfSpace, astralObjectsMap);
        galaxy.associateComposeAstralObjects();
        return galaxy;
    }

    public Collection<AstralObject> getAstralObjects() {
        return astralObjects.values();
    }

    /**
     * Associate SOLoon to all adjacent POLYanets.
     */
    private void associateComposeAstralObjects() {
        astralObjects.forEach((c, a) -> {
            if (a instanceof SOLoon) {
                nearCoordinates(c)
                        .stream()
                        .filter(astralObjects::containsKey)
                        .map(astralObjects::get)
                        .filter(astralObject -> astralObject instanceof POLYanet)
                        .forEach(astralObject -> ((POLYanet) astralObject).add((SOLoon) a));
            }
        });
    }

    private static Set<GalaxyCoordinate> nearCoordinates(GalaxyCoordinate coordinate) {
        Set<GalaxyCoordinate> nearCoordinates = new HashSet<>();
        for (int row = Math.abs(coordinate.row() - 1); row <= coordinate.row() + 1; row++) {
            for (int column = Math.abs(coordinate.column() - 1); column <= coordinate.column() + 1; column++) {
                nearCoordinates.add(new GalaxyCoordinate(row, column));
            }
        }
        return nearCoordinates;
    }

}
