package org.martynas.blogapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // ✅ Disable CSRF and frame options so H2 console works
            .csrf().disable()
            .headers().frameOptions().disable()
            .and()
            .authorizeHttpRequests((authz) -> authz
                // ✅ Allow public access to H2 console
                .antMatchers("/h2/**").permitAll()
                // ✅ Allow everything else for now (you can tighten later)
                .anyRequest().permitAll()
            );

        return http.build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

