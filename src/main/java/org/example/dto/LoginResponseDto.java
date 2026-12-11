package org.example.dto;

public class LoginResponseDto {

    private String accessToken;

    public String getAccessToken() {
        return accessToken;
    }
    public LoginResponseDto(String accessToken){
        this.accessToken = accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}
