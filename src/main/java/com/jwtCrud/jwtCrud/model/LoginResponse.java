package com.jwtCrud.jwtCrud.model;


public class LoginResponse {
    String jwt;

    public String getJwt() {
        return this.jwt;
    }

    public void setJwt(String jwt) {
        this.jwt = jwt;
    }


    public LoginResponse(String jwt) {
        this.jwt=jwt;
    }

}
