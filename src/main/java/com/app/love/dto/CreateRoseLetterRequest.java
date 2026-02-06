package com.app.love.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRoseLetterRequest {
    private String fromName;
    private String toName;
    private String letterText;
}
