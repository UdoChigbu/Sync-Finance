package com.example.sync_finance.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/splash", "/welcome", "/css/**", "/images/**", "/js/**").permitAll()
                .anyRequest().permitAll()   // <-- allow everything for now
            )
            .csrf(csrf -> csrf.disable());

        return http.build();
    }
}
