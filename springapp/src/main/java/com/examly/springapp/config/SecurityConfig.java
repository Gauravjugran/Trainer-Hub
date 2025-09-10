package com.examly.springapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Autowired
    UserDetailsService userDetailsService;
    @Autowired
    JwtAuthenticationFilter jwtAuthenticationFilter;
    @Autowired
    JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Value("${coordinator.role}")
    private String COORDINATOR_ROLE;

    @Value("${manager.role}")
    private String MANAGER_ROLE;

    public void configure(AuthenticationManagerBuilder authority) throws Exception {
        authority.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder);
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
                .userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder)
                .and().build();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.cors().and().csrf().disable()
                .authorizeHttpRequests(authrizeRequest -> authrizeRequest
                        .requestMatchers("/api/login", "/api/register", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/requirement", "/api/feedback").hasRole(MANAGER_ROLE)
                        .requestMatchers(HttpMethod.POST, "/api/trainer").hasRole(COORDINATOR_ROLE)
                        .requestMatchers(HttpMethod.GET, "/api/requirement/{requirementId}").hasRole(MANAGER_ROLE)
                        .requestMatchers(HttpMethod.GET, "/api/requirement", "/api/feedback", "/api/trainer")
                        .permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/requirement/trainer/{trainerId}").hasRole(MANAGER_ROLE)
                        .requestMatchers(HttpMethod.GET, "/api/trainer/{trainerId}", "/api/feedback/{feedbackId}")
                        .hasAnyRole(MANAGER_ROLE, COORDINATOR_ROLE)
                        .requestMatchers(HttpMethod.GET, "/api/feedback/user/{userId}").hasRole(MANAGER_ROLE)
                        .requestMatchers(HttpMethod.PUT, "/api/requirement/{requirementId}")
                        .hasAnyRole(MANAGER_ROLE, COORDINATOR_ROLE)
                        .requestMatchers(HttpMethod.PUT, "/api/trainer/{trainerId}").hasRole(COORDINATOR_ROLE)
                        .requestMatchers(HttpMethod.DELETE, "/api/requirement/{requirementId}").hasRole(MANAGER_ROLE)
                        .requestMatchers(HttpMethod.DELETE, "/api/trainer/{trainerId}").hasRole(COORDINATOR_ROLE)
                        .requestMatchers(HttpMethod.DELETE, "/api/feedback/{feedbackId}").hasRole(MANAGER_ROLE)
                        .anyRequest().authenticated())
                .exceptionHandling(exceptionHandling -> exceptionHandling
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint))
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    private SecurityScheme createAPIKeyScheme() {
        return new SecurityScheme().type(SecurityScheme.Type.HTTP)
                .bearerFormat("JWT")
                .scheme("bearer");
    }

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().addSecurityItem(new SecurityRequirement()
                .addList("Bearer Authentication"))
                .components(new Components().addSecuritySchemes("Bearer Authentication", createAPIKeyScheme()));
    }

}