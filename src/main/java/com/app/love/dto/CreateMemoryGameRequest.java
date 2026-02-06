package com.app.love.dto;

import lombok.Data;

@Data
public class CreateMemoryGameRequest {

    private String creatorName;
    private String partnerName;

    // First Place
    private String placeImageUrl;
    private String placeStory;
    private String placeQuestion;
    private String placeAnswer;

    // First Movie
    private String movieImageUrl;
    private String movieStory;
    private String movieQuestion;
    private String movieAnswer;

    // First Gift
    private String giftImageUrl;
    private String giftStory;
    private String giftQuestion;
    private String giftAnswer;
}
