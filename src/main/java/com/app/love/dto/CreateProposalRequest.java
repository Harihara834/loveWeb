package com.app.love.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProposalRequest {

    private String fromName;
    private String toName;
    private String message;
    private String theme;
    private String ringStyle;

}
