package com.jt_project.Doctor_appointment_booking_system.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfig {

    // JDBC authentication
	@Bean
	public UserDetailsManager userDetailsManager(DataSource dataSource) {

	    JdbcUserDetailsManager jdbcUserDetailsManager =
	            new JdbcUserDetailsManager(dataSource);

	    jdbcUserDetailsManager.setUsersByUsernameQuery(
	            "select username, password, true from person where username=?");

	    jdbcUserDetailsManager.setAuthoritiesByUsernameQuery(
	            "select username, role from person where username=?");

	    return jdbcUserDetailsManager;
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
     //This method controls who can access which API
	    http.authorizeHttpRequests(configurer ->
	            configurer

	                    .requestMatchers("/auth/**").permitAll()

	                    // Doctor APIs
	                    .requestMatchers(HttpMethod.GET, "/api/doctors")
	                    .hasAnyRole("DOCTOR","PATIENT","ADMIN")

	                    .requestMatchers(HttpMethod.GET, "/api/doctors/**")
	                    .hasAnyRole("DOCTOR","ADMIN")
	                    
	                    .requestMatchers(HttpMethod.DELETE, "/api/doctors/**")
	                    .hasAnyRole("ADMIN")
	                    
	                    
	                    // Schedule APIs
	                    .requestMatchers(HttpMethod.POST, "/api/schedules")
	                    .hasRole("DOCTOR")

	                    .requestMatchers(HttpMethod.GET, "/api/schedules/**")
	                    .hasAnyRole("DOCTOR","PATIENT","ADMIN")
	                    
	                    // Appointment APIs
	                    .requestMatchers(HttpMethod.POST, "/api/appointments").hasRole("PATIENT")
	                    
	                    .requestMatchers(HttpMethod.PUT, "/api/appointments")
	                    .hasAnyRole("DOCTOR","ADMIN")
	                    
	                    .requestMatchers(HttpMethod.GET, "/api/appointments/**")
	                    .hasAnyRole("DOCTOR","ADMIN")
	                    
	                    .requestMatchers(HttpMethod.DELETE, "/api/appointments/**")
	                    .hasAnyRole("PATIENT","DOCTOR","ADMIN")
	                    
	                     // Patient APIs
	                    .requestMatchers(HttpMethod.GET, "/api/patients")
	                    .hasAnyRole("DOCTOR","ADMIN")
	                    
	                    .requestMatchers(HttpMethod.GET, "/api/patients/**")
	                    .hasAnyRole("DOCTOR","ADMIN","PATIENT")
	                    
	                    .requestMatchers(HttpMethod.DELETE, "/api/patients/**")
	                    .hasAnyRole("PATIENT","ADMIN")
	                    
	                    .requestMatchers(HttpMethod.PUT, "/api/schedules/*/free")
	                    .hasAnyRole("DOCTOR","ADMIN")
	                    
	                    .requestMatchers(HttpMethod.DELETE, "/api/**")
	                    .hasAnyRole("DOCTOR","PATIENT","ADMIN")
	                    
	                    .anyRequest().authenticated()
	    );

	    http.httpBasic(Customizer.withDefaults());
	    http.csrf(csrf -> csrf.disable());

	    return http.build();
	}
}