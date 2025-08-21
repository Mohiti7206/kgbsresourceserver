//package com.example.OAuth20;
//
//import com.example.OAuth20.repository.UserRepository;
//import com.example.OAuth20.service.CustomUserDetailsService;
//import com.nimbusds.jose.jwk.JWK;
//import com.nimbusds.jose.jwk.JWKSet;
//import com.nimbusds.jose.jwk.RSAKey;
//import com.nimbusds.jose.jwk.source.JWKSource;
//import com.nimbusds.jose.proc.SecurityContext;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.ProviderManager;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.factory.PasswordEncoderFactories;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.oauth2.core.AuthorizationGrantType;
//import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
//import org.springframework.security.oauth2.jwt.JwtClaimsSet;
//import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
//import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
//import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
//import org.springframework.security.oauth2.server.authorization.config.annotation.web.configurers.OAuth2AuthorizationServerConfigurer;
//import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;
//import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
//import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
//import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenContext;
//import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.util.matcher.RequestMatcher;
//import org.springframework.context.annotation.Bean;
//import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenClaimsContext;
//import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenContext;
//import org.springframework.security.oauth2.server.authorization.web.OAuth2TokenEndpointFilter;
//import org.springframework.security.oauth2.core.endpoint.OAuth2AccessTokenResponse;
//import java.util.HashMap;
//import java.util.Map;
//import java.security.KeyPair;
//import java.security.KeyPairGenerator;
//import java.security.interfaces.RSAPrivateKey;
//import java.security.interfaces.RSAPublicKey;
//import java.time.Duration;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.UUID;import org.springframework.context.annotation.Bean;
//import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenClaimsContext;
//import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenContext;
//import org.springframework.security.oauth2.server.authorization.web.OAuth2TokenEndpointFilter;
//import org.springframework.security.oauth2.core.endpoint.OAuth2AccessTokenResponse;
//import java.util.HashMap;
//import java.util.Map;
//
//@Configuration
//public class AuthorizationServerConfig {
//
//    @Bean
//    public SecurityFilterChain authorizationServerSecurityFilterChain(HttpSecurity http) throws Exception {
//        OAuth2AuthorizationServerConfigurer authorizationServerConfigurer = new OAuth2AuthorizationServerConfigurer();
//
//                 authorizationServerConfigurer
//                .tokenEndpoint(tokenEndpoint ->
//                                 tokenEndpoint
//                                .accessTokenResponseHandler(new CustomTokenResponseHandler()));
//
//        RequestMatcher endpointsMatcher = authorizationServerConfigurer.getEndpointsMatcher();
//
//                 http
//                .securityMatcher(endpointsMatcher)
//                .authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
//                .csrf(csrf -> csrf.ignoringRequestMatchers(endpointsMatcher))
//                .formLogin(Customizer.withDefaults())  // ✅ This will fix the 401
//                .with(authorizationServerConfigurer, (config) -> {});
//
//
//        return http.build();
//    }
//
//
//
//
//
//
//    @Bean
//    public RegisteredClientRepository registeredClientRepository() {
//        RegisteredClient registeredClient = RegisteredClient.withId(UUID.randomUUID().toString())
//                .clientId("demo-client")
////                .clientSecret("{noop}secret123")
////                .clientSecret("$2a$10$1ocXmSAzqSmZb9KD8TG63ubrrYLQgxCTOS2zHYf//KhEdh6Ifdh82")
//                .clientSecret("$2a$10$scTRwKSecHwjTuXExwy99Ol3UJmcXCjpTdc5M15PMbeND.HgNNRsy")
//                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
//                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
//                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
//                .redirectUri("http://localhost:9006/callback")
//                .scope("read")
//                .tokenSettings(TokenSettings.builder()
//                        .accessTokenTimeToLive(Duration.ofSeconds(800))        // 👈 access_token = 800 sec
//                        .refreshTokenTimeToLive(Duration.ofSeconds(1100))     // 👈 refresh_token = 1500 sec
//                        .build())
//                .build();
//
//        return new InMemoryRegisteredClientRepository(registeredClient);
//    }
//
//
////💡 Interview-Ready Summary
////    This method registers a client application called "demo-client" with the Authorization Server.
////    It enables the client to use authorization_code and refresh_token grant types, authenticates using client_secret_basic,
////    and specifies allowed redirect URI,scopes, and token durations. The credentials and token settings are securely configured,
////    and everything is stored in memory for simplicity.
//// how to send this from the postman
//        // Authorization -> Auth type-> Basic Auth -> username - demo-client
////                                                 ->  Password - secret123
////  and $2a$10$scTRwKSecHwjTuXExwy99Ol3UJmcXCjpTdc5M15PMbeND.HgNNRsy =  String pwd= 	new BCryptPasswordEncoder().encode("secret123");
////  this is coming from postman as the plain pwd unencrypted when it comes here it gets matched with the  $2a$10$scTRwKSecHwjTuXExwy99Ol3UJmcXCjpTdc5M15PMbeND.HgNNRsy after the applying the bcrypt to (secret123) it
//    // gets matched with the $2a$10$scTRwKSecHwjTuXExwy99Ol3UJmcXCjpTdc5M15PMbeND.HgNNRsy if matched then  client is valid.
//    //
//
//// 		String credentials = "demo-client" + ":" + "secret123";
////		String base64Encoded = Base64.getEncoder().encodeToString(credentials.getBytes());
////		System.out.println("Authorization header: Basic " + base64Encoded);   == Authorization header: Basic ZGVtby1jbGllbnQ6c2VjcmV0MTIz
//    // this should be come from the postman Headers -> (Authorization -> Basic ZGVtby1jbGllbnQ6c2VjcmV0MTIz)
//    // meams whatever is our clinet-id and its password must  come from the postman in the form of  base64(clientId:clientSecret)
//    // the base64(clientId:clientSecret) will always give us the same result i.e static result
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
//    @Bean
//    public OAuth2TokenCustomizer<JwtEncodingContext> tokenCustomizer() {
//        return context -> {
//            if (context.getTokenType().getValue().equals("access_token")) {
//                JwtClaimsSet.Builder claims = context.getClaims();
//                claims.claim("custom_claim_1", "value1");
//                claims.claim("custom_claim_2", "value2");
////                claims.claim("role", "ROLE_role_admin");   //   @PreAuthorize("hasAuthority('ROLE_role_admin')") // grantedAuthoritiesConverter.setAuthorityPrefix("");  // NO prefix added in the resource server
//                claims.claim("role", "role_admin");   //   @PreAuthorize("hasAuthority('ROLE_role_admin')") // grantedAuthoritiesConverter.setAuthorityPrefix("");  // NO prefix added in the resource server                             or               @PreAuthorize("hasRole('role_admin')")  	authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
////                claims.claim("scp", "read ");
//                claims.claim("scp", "PERM_VIEW_DASHBOARD ");
//
//                // You can even get info from the principal (user)
//                String username = context.getPrincipal().getName();
//                claims.claim("user_name", username);
//            }
//        };
//    }
////    ✅ What this method does
////    This method defines a bean that adds custom data (claims) into the JWT access token generated by your OAuth 2.0 Authorization Server.
////    This bean is used to add extra information (custom claims) to the JWT access token, like user-specific data or custom flags.
////    It gets triggered during token generation,
////    checks if it’s an access token, and then adds fields like user_name and other custom values into the token’s payload.
//
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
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
//    @Bean
//    public JWKSource<SecurityContext> jwkSource() {
//        try {
//            String publicKeyPEM = new String(new ClassPathResource("keys/public_key.pem").getInputStream().readAllBytes());
//            String privateKeyPEM = new String(new ClassPathResource("keys/private_key.pem").getInputStream().readAllBytes());
//
//            RSAPublicKey publicKey = PemUtils.readPublicKey(publicKeyPEM);
//            RSAPrivateKey privateKey = PemUtils.readPrivateKey(privateKeyPEM);
//
//            RSAKey rsaKey = new RSAKey.Builder(publicKey)
//                    .privateKey(privateKey)
//                    .keyID("auth-server-key")
//                    .build();
//
//            JWKSet jwkSet = new JWKSet(rsaKey);
//            return (jwkSelector, securityContext) -> jwkSelector.select(jwkSet);
//
//        } catch (Exception e) {
//            throw new IllegalStateException("Failed to load RSA keys", e);
//        }
//    }
////    This method loads RSA key pairs from PEM files, builds a JWKSet, and exposes
////    it via a JWKSource bean. This is used by the Spring Authorization Server to sign
////    JWT tokens and serve public keys to clients so they can verify tokens securely.
//    // Load PEM files - Reads public and private RSA keys from files in the resources/keys directory.
//    //Parse PEM keys - Converts the PEM text into RSAPublicKey and RSAPrivateKey Java objects using a utility (PemUtils is a custom or third-party class).
//    // Create an RSAKey (JWK format)-  Constructs a JWK (JSON Web Key) from the RSA key pair and assigns it a key ID.
//// Build a JWK Set   - Wraps the RSA key in a JWKSet so the server can expose it publicly.
//    // Create the JWKSource - Provides a lambda function to return the relevant keys when Spring Security asks for them.
////Handles failure gracefully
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
////        @Bean
////    public AuthorizationServerSettings authorizationServerSettings() {
////        return AuthorizationServerSettings.builder()
////                .issuer("http://localhost:9006")
////                .build();
////    }
//}
