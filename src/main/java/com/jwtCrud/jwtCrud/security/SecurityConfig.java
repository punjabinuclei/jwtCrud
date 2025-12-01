package com.jwtCrud.jwtCrud.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.jwtCrud.jwtCrud.config.AuthEntryPoint;

@Configuration
public class SecurityConfig {

    @Autowired
    JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    AuthenticationProvider authenticationProvider;

    @Autowired
    AuthEntryPoint authEntryPoint;

    private final String[] WHITE_LIST_URL = { "/login" };

    @Bean
    SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {

        httpSecurity.csrf(csrf -> csrf.disable());

        httpSecurity.sessionManagement(
                sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        httpSecurity.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        httpSecurity.authenticationProvider(authenticationProvider);

        httpSecurity.authorizeHttpRequests(httpConfig -> {

            httpConfig.requestMatchers(WHITE_LIST_URL).permitAll()
                    .requestMatchers("/api/**").hasAnyAuthority("USER")
                    .requestMatchers(HttpMethod.POST, "/leave/user").hasAnyAuthority("USER")
                    .requestMatchers(HttpMethod.GET, "/leave/user").hasAnyAuthority("USER", "ADMIN")
                    .requestMatchers(HttpMethod.GET, "/leave/comment").hasAnyAuthority("USER")
                    .requestMatchers(HttpMethod.PUT, "/leave/status").hasAnyAuthority("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/leave").hasAnyAuthority("ADMIN")
                    .requestMatchers(HttpMethod.GET, "/leave/days").hasAnyAuthority("ADMIN")
                    .anyRequest().authenticated();
        });

        httpSecurity.exceptionHandling(exceptionConfig -> exceptionConfig.authenticationEntryPoint(authEntryPoint));

        return httpSecurity.build();

    }

}
