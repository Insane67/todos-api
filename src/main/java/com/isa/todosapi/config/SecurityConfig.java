package com.isa.todosapi.config;

import com.isa.todosapi.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final UserRepository userRepository;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(UserRepository userRepository, JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.userRepository = userRepository;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    // Server a gelen username e göre user ı bulup döndüren method
    @Bean
    UserDetailsService userDetailsService(){
        return username -> userRepository.findByEmail(username)
                .orElseThrow(()->new UsernameNotFoundException("User not found"));//orElseThrow, eğer user varsa user ı döndürüyor, yoksa exception fırlatıyor
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


    // Normalde arka planda otomatik çalışır ama biz manuel olarak da tanımlayabiliriz
    // Çünkü JWT için authenticationManager a ihtiyacımız var.
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
        return config.getAuthenticationManager();
    }

    // Authenticated değilse burası çalışacak.Çümkü burası authentication entry point
    // Yetkisiz erişim durumunda (giriş yapılmamış/token geçersiz) kullanıcıya dönülecek hata yanıtını yapılandırır.
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint(){

        return (request, response, authException) -> {

            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json");
            response.setHeader("WWW-Authenticate", ""); // Browser'ın otomatik login popup göstermesini engellemek için WWW-Authenticate header'ı boş bırakılır
            response.getWriter().write("{\"error\":\"Unauthorized access\"}");//json formatında hata mesajı

        };

    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{

        http.authorizeHttpRequests(configurer -> configurer
                .requestMatchers("/api/auth/**","/swagger-ui/**","/v3/api-docs/**","/swagger-resources/**","/webjars/**","/docs").permitAll()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
        );

        http.csrf(csrf -> csrf.disable()); // CSRF korumasını devre dışı bırak

        //http.cors(Customizer.withDefaults()); // Bunu ben kendim ekledim.Swagger da network fail gibi bir hata veriyordu

        http.exceptionHandling(exceptionHandling ->
                exceptionHandling.authenticationEntryPoint(authenticationEntryPoint())// Yetkisiz erişim durumunda özel entry point'i kullan
        );

        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));// JWT ile çalıştığımız için oturum yönetimini stateless yapıyoruz

        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }










}
