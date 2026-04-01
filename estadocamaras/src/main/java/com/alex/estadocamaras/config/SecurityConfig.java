package com.alex.estadocamaras.config; // O com.alex.estadocamaras.config si creas la carpeta

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desactivamos CSRF (necesario para pruebas POST)
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // Permitimos todas las peticiones por ahora
                );

        return http.build();
    }
}