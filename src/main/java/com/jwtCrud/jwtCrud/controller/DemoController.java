package com.jwtCrud.jwtCrud.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwtCrud.jwtCrud.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/api")
public class DemoController {

    @Autowired
    JwtUtil jwtUtil;

    @GetMapping("/hello")
    public String getMethodName(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7).trim();

    String userName = jwtUtil.extractUsername(token);

    return userName + " : says hello";
    }

}
