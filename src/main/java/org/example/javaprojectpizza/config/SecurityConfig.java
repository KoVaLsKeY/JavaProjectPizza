package org.example.javaprojectpizza.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.FlashMap;
import org.springframework.web.servlet.support.SessionFlashMapManager;
import org.springframework.security.authentication.DisabledException;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/auth/**",
                                "/error",
                                "/css/**",
                                "/images/**"
                        ).permitAll()
                        .requestMatchers("/manager/**").hasRole("MANAGER")
                        .requestMatchers("/cook/**").hasRole("COOK")
                        .requestMatchers("/courier/**").hasRole("COURIER")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/auth/login")
                        .loginProcessingUrl("/auth/login")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .successHandler((request, response, authentication) -> {
                            boolean isManager = authentication.getAuthorities().stream()
                                    .anyMatch(a -> "ROLE_MANAGER".equals(a.getAuthority()));
                            boolean isCook = authentication.getAuthorities().stream()
                                    .anyMatch(a -> "ROLE_COOK".equals(a.getAuthority()));
                            boolean isCourier = authentication.getAuthorities().stream()
                                    .anyMatch(a -> "ROLE_COURIER".equals(a.getAuthority()));

                            if (isManager) {
                                response.sendRedirect("/manager/pizzas");
                            } else if (isCook) {
                                response.sendRedirect("/cook");
                            } else if (isCourier) {
                                response.sendRedirect("/courier");
                            } else {
                                response.sendRedirect("/");
                            }
                        })
                        .failureHandler((request, response, exception) -> {
                            String attributeName = exception instanceof DisabledException
                                    ? "emailNotVerified"
                                    : "loginError";
                            addFlashAttribute(request, response, attributeName);
                            response.sendRedirect("/auth/login");
                        })
                        .permitAll()
                )
                .logout(logout -> logout
                    .logoutUrl("/auth/logout")
                    .logoutSuccessHandler((request, response, authentication) -> {
                        addFlashAttribute(request, response, "logoutSuccess");
                        response.sendRedirect("/auth/login");
                    })
                    .permitAll()
                );

        return http.build();
    }

    private void addFlashAttribute(HttpServletRequest request, HttpServletResponse response, String attributeName) {
        FlashMap flashMap = new FlashMap();
        flashMap.put(attributeName, true);
        new SessionFlashMapManager().saveOutputFlashMap(flashMap, request, response);
    }
}
