package dev.gustavosa.inclusaodigital.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * O painel mostra nome, telefone e respostas dos participantes, então exige
 * login. O fluxo da oficina continua aberto: o idoso não tem senha.
 * Há um único facilitador, com a credencial vinda do ambiente.
 */
@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/admin/entrar").permitAll()
                        .requestMatchers("/admin/**").authenticated()
                        .anyRequest().permitAll())
                .formLogin(form -> form
                        .loginPage("/admin/entrar")
                        .defaultSuccessUrl("/admin/dashboard")
                        .failureUrl("/admin/entrar?erro"))
                .logout(logout -> logout
                        .logoutUrl("/admin/sair")
                        .logoutSuccessUrl("/admin/entrar?saiu"))
                .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService facilitador(@Value("${oficina.admin.user}") String user,
                                   @Value("${oficina.admin.password}") String password,
                                   PasswordEncoder encoder) {
        if (password.isBlank()) {
            throw new IllegalStateException("Defina ADMIN_PASSWORD: o painel não pode subir sem senha.");
        }
        return new InMemoryUserDetailsManager(User.withUsername(user)
                .password(encoder.encode(password))
                .roles("FACILITADOR")
                .build());
    }
}
