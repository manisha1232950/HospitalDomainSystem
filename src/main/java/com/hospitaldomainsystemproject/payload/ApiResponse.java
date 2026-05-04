package com.hospitaldomainsystemproject.payload;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ApiResponse {

    private String message;
    private boolean success;
    private Object data;

    public ApiResponse() {
    }

    public ApiResponse(String message, boolean success, Object data) {
        this.message = message;
        this.success = success;
        this.data = data;
    }

}

