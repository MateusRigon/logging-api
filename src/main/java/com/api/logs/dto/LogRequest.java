package com.api.logs.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogRequest {

    private String event;
    private String message;
}
