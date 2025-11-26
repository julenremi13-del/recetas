package com.recetas.recetas.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity

public class WebSecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((requests) -> requests
                // Páginas públicas
                .requestMatchers("/", "/recetas", "/recetas/", "/ingredientes", "/ingredientes/", "/css/**", "/images/**").permitAll()

                // Acciones restringidas (CRUD)
                .requestMatchers("/recetas/crear", "/recetas/actualizar", "/recetas/borrar").authenticated()
                .requestMatchers("/ingredientes/crear", "/ingredientes/actualizar", "/ingredientes/borrar").authenticated()

                // El resto también es público
                .anyRequest().permitAll()

        ).formLogin((form) -> form
                .loginPage("/login").permitAll()
                .defaultSuccessUrl("/", true)
        ).logout((logout) -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .clearAuthentication(true)
                .permitAll()
        );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("admin")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user);
    }
}
