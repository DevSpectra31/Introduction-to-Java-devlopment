package com.example.DB_Authentication.dto;

import lombok.Getter;
import lombok.Setter;


public class LoginResponseDto {

    private String AccessToken;

    public LoginResponseDto(String accessToken) {
        AccessToken = accessToken;
    }

    public String getAccessToken() {
        return AccessToken;
    }

    public void setAccessToken(String accessToken) {
        AccessToken = accessToken;
    }
}
