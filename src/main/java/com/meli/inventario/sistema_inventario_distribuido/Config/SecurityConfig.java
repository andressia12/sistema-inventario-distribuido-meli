package com.meli.inventario.sistema_inventario_distribuido.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // CSRF debe ignorar H2
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
                .disable() // si ya quieres deshabilitarlo completamente
            )
            // Sesión stateless
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // Rutas públicas
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/user/**", "/h2-console/**").permitAll() // permitimos H2
                .anyRequest().authenticated()
            )
            // Headers para permitir iframe de H2
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            )
            // Manejo de excepciones
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((request, response, authException) -> {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\":\"Unauthorized\",\"message\":\"Token de acceso requerido\"}");
                })
            )
            // Filtro JWT
            .addFilterBefore(new JwtFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}

