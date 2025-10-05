package com.dileep.springSecurityEx.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration // telling spring that this is config class
@EnableWebSecurity // asking spring for the custom security
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;
    @Autowired
     private UserDetailsService userDetailsService;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(Customizer -> Customizer.disable())
                .authorizeHttpRequests( request -> request
                        .requestMatchers("register","login").permitAll()
                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults()) // now it will give basic in psotman
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))// will create new session id for evry requets so disable for formlogin for web
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
                    // but it will work with postman
                    //  http.formLogin(Customizer.withDefaults());// for web it will return html page in postman
    }




//@Bean
//    public UserDetailsService userDetailsService() {
//    UserDetails user1 = User
//            .withDefaultPasswordEncoder()
//            .username("aditya")
//            .password("a@123")
//            .roles("USER")
//            .build();
//
//    UserDetails user2 = User
//            .withDefaultPasswordEncoder()
//            .username("chintuu")
//            .password("c@123")
//            .roles("USER")
//            .build();
//        return new InMemoryUserDetailsManager(user1,user2); // indirectly this implemets the userdetails service
//}

    @Bean
    public  AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider  provider = new DaoAuthenticationProvider();

        provider.setPasswordEncoder(new BCryptPasswordEncoder(10));
        provider.setUserDetailsService(userDetailsService);
        return  provider;//indirectly it is implementing authenticationn provider


    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }


}
