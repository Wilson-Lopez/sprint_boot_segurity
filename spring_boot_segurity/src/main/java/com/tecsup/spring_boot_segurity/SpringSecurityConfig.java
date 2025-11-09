package com.tecsup.spring_boot_segurity;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.tecsup.spring_boot_segurity.services.JpaUserDetailsService;
import com.tecsup.spring_boot_segurity.handiers.LoginSuccessHandler;

@Configuration
public class SpringSecurityConfig {

    private final LoginSuccessHandler successHandler;
    private final JpaUserDetailsService userDetailsService;

    public SpringSecurityConfig(LoginSuccessHandler successHandler, JpaUserDetailsService userDetailsService) {
        this.successHandler = successHandler;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/", "/index", "/login", "/error_404",
                                "/css/**", "/js/**", "/images/**", "/locale"
                        ).permitAll() // 👈 estas rutas no requieren autenticación
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .permitAll()
                        .successHandler(successHandler)
                )
                .logout(logout -> logout.permitAll());

        return http.build();
    }
}
