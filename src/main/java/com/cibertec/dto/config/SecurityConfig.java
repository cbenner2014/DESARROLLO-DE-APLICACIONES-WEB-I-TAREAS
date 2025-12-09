package com.cibertec.dto.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable()) // para simplificar pruebas con Postman / navegador
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/publico/**").permitAll() // si quisieras tener algo público
                .anyRequest().authenticated()               // todo lo demás requiere login
            )
            .httpBasic(Customizer.withDefaults());          // activa Basic Auth

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails usuario = User.withUsername("benner")
                // {noop} indica que no se está usando encoder (solo para demo)
                .password("{noop}1234")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(usuario);
    }
}
