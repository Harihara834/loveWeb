package com.app.love.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GuessResponse {

    private boolean correct;
    private String actualAnswer;

    private String imageUrl;
    private String story;
    private String question;

    private String reactionMessage; 
}
