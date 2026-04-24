package com.example.ucy.cs.epl425.HRS.security;

import org.springframework.security.config.Customizer;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.example.ucy.cs.epl425.HRS.services.PersonService.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .userDetailsService(userDetailsService)
                .authorizeHttpRequests(auth -> auth

                        // PUBLIC
                        .requestMatchers(HttpMethod.POST, "/api/persons/**").permitAll()

                        // PERSONS
                        .requestMatchers(HttpMethod.GET, "/api/persons").hasAuthority("MANAGER")
                        .requestMatchers(HttpMethod.DELETE, "/api/persons/**").hasAuthority("MANAGER")
                        .requestMatchers(HttpMethod.PUT, "/api/persons/**").hasAuthority("MANAGER")

                        // RESERVATIONS
                        // .requestMatchers(HttpMethod.GET, "/api/reservations").hasAuthority("MANAGER")
                        .requestMatchers(HttpMethod.DELETE, "/api/reservations/**").hasAuthority("MANAGER")

                        // GUEST + MANAGER (authenticated users)
                        .requestMatchers(HttpMethod.GET, "/api/persons/*").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/reservations/*").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/reservations/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/reservations/**").authenticated()

                        // everything else
                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()));

        return http.build();
    }

    @SuppressWarnings("deprecation")
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowCredentials(true);
        configuration.setAllowedOrigins(Arrays.asList("http://localhost"));
        configuration.setAllowedMethods(Arrays.asList(CorsConfiguration.ALL)); // e.g. GET, POST, PATCH, PUT, DELETE,
                                                                               // OPTIONS, HEAD
        configuration.setAllowedHeaders(Arrays.asList(CorsConfiguration.ALL));
        // configuration.setMaxAge(3600L);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
