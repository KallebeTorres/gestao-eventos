package com.skg.gestao_eventos.infra.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    @Autowired
    private SecurityFilter securityFilter;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
    return httpSecurity
            .csrf( csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(authorize -> authorize

                    .requestMatchers(
                            "/swagger-ui/**",
                            "/swagger-ui.html",
                            "/v3/api-docs/**",
                            "/v3/api-docs",
                            "/webjars/**"
                    ).permitAll()

                    // 🔐 AUTH liberado
                    .requestMatchers("/auth/**").permitAll()

                    // 🔐 ROLE ADMIN
                    .requestMatchers(HttpMethod.PATCH, "/auth/*/role").hasRole("ADMIN")

                    .requestMatchers(HttpMethod.PATCH, "/inscricoes/**").authenticated()
                    .requestMatchers(HttpMethod.GET, "/inscricoes").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PATCH, "/minhas").authenticated()

                    .requestMatchers(HttpMethod.PUT, "/users/me").authenticated()
                    .requestMatchers(HttpMethod.PUT, "/users/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/users/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.GET, "/users/**").hasRole("ADMIN")

                    .requestMatchers(HttpMethod.GET, "/eventos/**").permitAll()
                    .requestMatchers(HttpMethod.POST, "/eventos").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.PUT, "/eventos/**").hasRole("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/eventos/**").hasRole("ADMIN")

                    .anyRequest().authenticated()
            )
            .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
            .build();
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception{
        return authenticationConfiguration.getAuthenticationManager();
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
