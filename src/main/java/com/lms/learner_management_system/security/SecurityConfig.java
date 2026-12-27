package com.lms.learner_management_system.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",
                                "/actuator/health"
                        ).permitAll()

                        // Public school profile read
                        .requestMatchers(HttpMethod.GET, "/api/schools", "/api/schools/*").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/schools").hasRole("SUPER_ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/schools/*").hasRole("SUPER_ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/api/schools/*/deactivate").hasRole("SUPER_ADMIN")

                        // Users
                        .requestMatchers("/api/users/**").hasRole("SUPER_ADMIN")

                        // Resources
                        .requestMatchers(HttpMethod.POST, "/api/resources")
                        .hasAnyRole("SUPER_ADMIN", "CIRCUIT_MANAGER", "SCHOOL_ADMIN", "TEACHER")
                        .requestMatchers(HttpMethod.GET, "/api/resources", "/api/resources/*").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/resources/*/download").authenticated()

                        // Announcements
                        .requestMatchers(HttpMethod.GET, "/api/schools/*/announcements").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/schools/*/announcements")
                        .hasAnyRole("SUPER_ADMIN", "CIRCUIT_MANAGER", "SCHOOL_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/schools/*/announcements/*")
                        .hasAnyRole("SUPER_ADMIN", "CIRCUIT_MANAGER", "SCHOOL_ADMIN")

                        // Admission enquiry PDF (public)
                        .requestMatchers(HttpMethod.POST, "/api/admissions/enquiry/pdf").permitAll()

                        // Analytics
                        .requestMatchers("/api/analytics/**")
                        .hasAnyRole("SUPER_ADMIN", "CIRCUIT_MANAGER")

                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}