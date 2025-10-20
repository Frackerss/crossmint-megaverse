package com.crossmint.megaverse.service.api.response;

import lombok.Data;

import java.util.List;

@Data
public class GoalResponse {
    private List<List<String>> goal;
}
