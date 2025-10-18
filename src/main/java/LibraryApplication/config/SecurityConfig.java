package LibraryApplication.config;

import LibraryApplication.services.PersonDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final PersonDetailsService personDetailsService;

    @Autowired
    public SecurityConfig(PersonDetailsService personDetailsService) {
        this.personDetailsService = personDetailsService;
    }

    // HTTP безопасность
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        // каждый имеет доступ к странице логина и ошибкам
                        .requestMatchers("/auth/login", "/auth/registration", "/error").permitAll()
                        // остальные требуют аутентификации
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        // представление логина
                        .loginPage("/auth/login")
                        // обработка логина
                        .loginProcessingUrl("/process_login")
                        // при успешной аутентификации
                        .defaultSuccessUrl("/books", true)
                        // при неудачной аутентификации
                        .failureUrl("/auth/login?error")
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")  // URL для выхода
                        .logoutSuccessUrl("/auth/login")  // перенаправление после выхода
                        .invalidateHttpSession(true)  // уничтожить сессию
                        .clearAuthentication(true)  // очистить аутентификацию
                )
                .build();
    }

    // компонент, управляющий аутентификацией
    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        // билдер для настройки аутентификации
        AuthenticationManagerBuilder authManBuilder =
                http.getSharedObject(AuthenticationManagerBuilder.class);

        authManBuilder
                // загрузка пользователя
                .userDetailsService(personDetailsService)
                // шифр пароля
                .passwordEncoder(getPasswordEncoder());

        return authManBuilder.build();
    }

    @Bean
    public PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
}