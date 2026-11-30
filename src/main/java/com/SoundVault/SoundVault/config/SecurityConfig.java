package com.SoundVault.SoundVault.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.SoundVault.SoundVault.service.CustomerUserDetailsService;

@Configuration 
@EnableWebSecurity 
public class SecurityConfig {
    
    @Autowired
private CustomerUserDetailsService customerUserDetailsService;
    @Bean 
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
public DaoAuthenticationProvider authenticationProvider() {

    DaoAuthenticationProvider authProvider =
        new DaoAuthenticationProvider(customerUserDetailsService);

    authProvider.setPasswordEncoder(passwordEncoder());

    return authProvider;
}

    @Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

    http
        .authenticationProvider(authenticationProvider())
        .authorizeHttpRequests(auth -> auth

        // staff and admin only
        .requestMatchers("/add-product").hasAnyRole("STAFF", "ADMIN")

        // public
        .requestMatchers(
            "/", 
            "/about",
            "/shop",
            "/product",
            "/product/**",
            "/register", 
            "/userlogin",
            "/css/**",
            "/images/**",
            "/h2-console/**"
        ).permitAll()

        // Everything else requires authentication
        .anyRequest().authenticated()
    )

        // Custom login page
        .formLogin(form -> form
        .loginPage("/userlogin")
        .loginProcessingUrl("/login")
        .usernameParameter("username")
        .passwordParameter("password")
        .defaultSuccessUrl("/", true)
        .failureUrl("/userlogin?error")
        .permitAll()
    )

        .headers(headers -> headers
    .frameOptions(frame -> frame.sameOrigin())
)
.csrf(csrf -> csrf
    .ignoringRequestMatchers("/h2-console/**")
);

    return http.build();
}
}
