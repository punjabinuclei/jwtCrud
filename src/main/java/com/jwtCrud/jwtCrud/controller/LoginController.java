package com.jwtCrud.jwtCrud.controller;

import org.springframework.web.bind.annotation.RestController;

import com.jwtCrud.jwtCrud.model.LoginRequest;
import com.jwtCrud.jwtCrud.model.LoginResponse;
import com.jwtCrud.jwtCrud.service.LoginService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class LoginController {

    @Autowired
    LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<Object> loginUser(@RequestBody LoginRequest loginRequest) {
        return loginService.loginUser(loginRequest);
    }

}
