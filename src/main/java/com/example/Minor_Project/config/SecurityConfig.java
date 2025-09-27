package com.example.Minor_Project.config;

import com.example.Minor_Project.entity.Role;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // API access
                        .requestMatchers("/api/admin/**").hasAuthority(Role.ADMIN.name())
                        .requestMatchers("/api/customer/**").hasAuthority(Role.CUSTOMER.name())
                        .requestMatchers("/api/seller/**").hasAuthority(Role.SELLER.name())
                        // Static resources and index.html
                        .requestMatchers("/index.html", "/css/**", "/js/**", "/images/**", "/content/**", "/public/**").permitAll()
                        // All other requests require authentication
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .defaultSuccessUrl("/index.html", true) // redirect to index.html after login
                )
                .httpBasic(Customizer.withDefaults());

        return httpSecurity.build();
    }

}
