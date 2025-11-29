package com.jwtCrud.jwtCrud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Service;

import com.jwtCrud.jwtCrud.model.LoginRequest;
import com.jwtCrud.jwtCrud.model.LoginResponse;
import com.jwtCrud.jwtCrud.util.JwtUtil;

@Service
public class LoginService {

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    UserDetailsService userDetailsService;

    @Autowired
    AuthenticationProvider authenticationProvider;

    public ResponseEntity<Object> loginUser(LoginRequest loginRequest) {

        try {
            UserDetails userDb = userDetailsService.loadUserByUsername(loginRequest.getEmailId());

            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                    loginRequest.getEmailId(), loginRequest.getPassword());

            authenticationProvider.authenticate(authenticationToken);

            String token = jwtUtil.generateToken(userDb);

            return ResponseEntity.ok(new LoginResponse(token));
        } catch (UsernameNotFoundException exception) {
            return ResponseEntity.status(404).body("User does not exist");
        }
    }
}
