package com.budgetbuddy.budgetbuddy.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//		http.csrf().disable().authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
		http.authorizeHttpRequests(auth -> auth.requestMatchers("/api/gemini**").permitAll()
				.requestMatchers("/login/**", "/error").permitAll().anyRequest().authenticated())
		.oauth2Login(Customizer.withDefaults())
		.logout(logout -> logout.logoutUrl("/").permitAll());
		
		return http.build();
	}

}
