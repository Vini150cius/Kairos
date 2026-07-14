package com.vinicius_porto.kairos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Config mínima só pra liberar os endpoints durante o desenvolvimento.
 * Como o spring-boot-starter-security está no pom, sem isso todo request
 * exigiria login com senha gerada no console.
 *
 * Antes de ir pra produção, troque o permitAll() por regras reais de
 * autenticação/autorização.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            );
        return http.build();
    }
}
