//package com.example.OAuth20;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//import static org.springframework.security.config.Customizer.withDefaults;
//
//@Configuration
//public class DefaultSecurityConfig {
////    //http://localhost:9006/home
//    @Bean
//    public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
//        http
////            .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())   // in this case every endpoints of the controller required a username and password to access the endpoint.
//                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())   //if we apply this then no any username and password is required for the /home but the username and password is required for the /token
//                .formLogin(withDefaults());  // .formLogin(withDefaults()) enables the built-in Spring Security login form with default settings. It's a quick way to secure endpoints with minimal setup.
//        return http.build();
//    }
//
//
///*
//
//
////🔐 defaultSecurityFilterChain
////Purpose: Secures all general web requests in your app.
////
////Used For: Login page, custom APIs, admin/dashboard endpoints, etc.
////
////Example: /home, /profile, /api/**
//
//// Configures: Basic form login and global authentication rules.
//
//
//
//
//
//
//
//
////🔐 How /home is Protected
////When a user hits:
////
////GET http://localhost:8080/home
//
////➤ Case 1: User is NOT logged in
////Spring will redirect them to the login page (/login).
////
////        After login, they will be redirected back to /home.
//
//
//
////➤ Case 2: User is already logged in
////The request proceeds and the /home controller returns:
//
////Welcome to the protected home page!
//
////🧠 Why This Happens
////Your defaultSecurityFilterChain has:
//
////auth.anyRequest().authenticated()
//
//
////This tells Spring:
////        “Don’t allow access to any endpoint unless the user is authenticated.”
//
//
////✅ Summary (for Interview)
////The /home endpoint is protected by Spring Security because defaultSecurityFilterChain enforces authentication for all requests.
////If a user isn't logged in, Spring automatically redirects them to a login page. After successful login, they can access /home.
//
//
//// this is the filter part of the filter chain protects all the endpoints that are the part of the project and it will protect all the normal endpoints
//// that are the not the part of the oauth2 like /token and it will ask the password for the /home because we have given the auth -> auth.anyRequest().authenticated()
//// means all the request must be authenticated so just fill username and password before accessing the endpoint.
//
//
// */
//
//
//
////    @Bean
////    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
////        http
////                .authorizeHttpRequests(auth -> auth
////                        .requestMatchers("/custom-login", "/css/**").permitAll()
////                        .anyRequest().authenticated()
////                )
////                .formLogin(form -> form
////                        .loginPage("/custom-login")               // your login page
////                        .loginProcessingUrl("/do-login")          // URL the form submits to
////                        .defaultSuccessUrl("/home", true)         // redirect after success
////                        .failureUrl("/custom-login?error=true")   // redirect on failure
////                        .permitAll()
////                );
////
////        return http.build();
////
//// //     every time u make any  call then it will ask for the username and password and
//// //     landed u to the homepage and if any other api
//////
////// 🧪 Real-World Example:
//////        URL	             Access Without Login?	            What Happens Without Login?
///////     custom-login	         ✅   Yes	                        Opens your custom login form
///////     home	                ❌                                   No	Redirects to /custom-login
//////      /api/data	            ❌                               No	Redirects to /custom-login
//////      /admin/settings	        ❌                               No	Redirects to /custom-login
////    }
//
//
//
//
//
//
//
//
//
//
//
//
//}
//
