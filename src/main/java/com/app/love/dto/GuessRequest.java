package com.app.love.dto;

import lombok.Data;

@Data
public class GuessRequest {
    private String type; // PLACE | MOVIE | GIFT
    private String guess;
}
