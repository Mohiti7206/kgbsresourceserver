package com.example.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.beans.factory.annotation.Value;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;

//import org.springframework.security.oauth2.jwt.JwtGrantedAuthoritiesConverter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true) // 👈 Add this here
public class SecurityConfiguration   {

	@Value("${config.oauth2.publicKey}")
	private String publicKey;

	@Autowired
	private CustomAccessDeniedHandler accessDeniedHandler;

//
//	@Autowired
//	private RateLimitingFilter rateLimitingFilter;

//	@Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//		http
//				.addFilterBefore(rateLimitingFilter, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class)
//				.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
//				.oauth2ResourceServer(oauth2 -> oauth2.jwt());
//
//		return http.build();
//	}
//





	@Bean
	public AuthenticationEntryPoint customAuthEntryPoint() {
		return new AuthenticationEntryPoint() {
			@Override
			public void commence(HttpServletRequest request, HttpServletResponse response,
								 org.springframework.security.core.AuthenticationException authException)
					throws IOException, ServletException {

				Throwable cause = authException.getCause();
				if (cause instanceof JwtException) {
					String message = cause.getMessage().toLowerCase();
					if (message.contains("expired")) {
						System.out.println("Access token is expired!"); // Log to console
					} else {
						System.out.println("Invalid token: " + cause.getMessage());
					}
				} else if (authException instanceof InvalidBearerTokenException) {
					System.out.println("Invalid bearer token!");
				} else {
					System.out.println("Authentication failed: " + authException.getMessage());
				}

				// Send 401 Unauthorized to client
				response.sendError(HttpServletResponse.SC_UNAUTHORIZED, authException.getMessage());
			}
		};
	}


	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
// Enable CORS
				.cors(withDefaults()) // ✅ Add this
				// Add rate limiting filter before security filters
//				.addFilterBefore(rateLimitingFilter,
//						org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class)
				.authorizeHttpRequests(auth -> auth
						.anyRequest().authenticated()  // ⬅️ Any valid token can access
				)

				.exceptionHandling(exceptions -> exceptions
						.accessDeniedHandler(accessDeniedHandler)  // <-- add this here
						.authenticationEntryPoint(customAuthEntryPoint()) // <-- Add this
				)
				.oauth2ResourceServer(oauth2 -> oauth2
						.jwt(jwt -> {
                                    try {
                                        jwt
                                                .decoder(jwtDecoder());
												jwt.jwtAuthenticationConverter(jwtAuthenticationConverter());  // <<<<< Add this line
                                    } catch (Exception e) {
                                        throw new RuntimeException(e);
                                    }
                                } // ⬅️ Custom decoder with public key
						)
				);
		return http.build();
	}










//	@Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//				http
//				.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
//				.oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt.decoder(jwtDecoder())));
//
//		return http.build();
//	}

//	@Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity http,
//												   CustomAuthenticationEntryPoint customAuthEntryPoint,
//												   CustomAccessDeniedHandler customAccessDeniedHandler) throws Exception {
//		http
//				.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
//				.oauth2ResourceServer(oauth2 -> oauth2
//						.jwt(jwt -> jwt.decoder(jwtDecoder()))
//				)
//				.exceptionHandling(ex -> ex
//						.authenticationEntryPoint(customAuthEntryPoint)
//						.accessDeniedHandler(customAccessDeniedHandler)
//				);
//		return http.build();
//	}



//	@Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity http,
//												   CustomAuthenticationEntryPoint customAuthEntryPoint,
//												   CustomAccessDeniedHandler customAccessDeniedHandler) throws Exception {
//		http
//				.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
//				.oauth2ResourceServer(oauth2 -> oauth2
//						.jwt(jwt -> jwt
//								.decoder(jwtDecoder())
//								.jwtAuthenticationConverter(jwtAuthenticationConverter2()) // 👈 Add this line
//						)
//				)
//				.exceptionHandling(ex -> ex
//						.authenticationEntryPoint(customAuthEntryPoint)
//						.accessDeniedHandler(customAccessDeniedHandler)
//				);
//
//		return http.build();
//	}














	@Bean
	public JwtDecoder jwtDecoder() throws Exception {
		String key = Files.readString(Paths.get("E:/ResourceserverExperi/t1/ResourceServerCode/OAuth2.0/src/main/resources/keys/public_key.pem"));
		key = key.replace("-----BEGIN PUBLIC KEY-----", "")
				.replace("-----END PUBLIC KEY-----", "")
				.replaceAll("\\s+", "");
		byte[] decoded = Base64.getDecoder().decode(key);
		X509EncodedKeySpec spec = new X509EncodedKeySpec(decoded);
		KeyFactory kf = KeyFactory.getInstance("RSA");
		PublicKey publicKey = kf.generatePublic(spec);
		return NimbusJwtDecoder.withPublicKey((RSAPublicKey) publicKey).build();
	}
//	@Bean
//	public JwtDecoder jwtDecoder() {
//		return NimbusJwtDecoder.withPublicKey(getPublicKey()).build();
//	}



	private RSAPublicKey getPublicKey() {
		try {
			return (RSAPublicKey) KeyFactory.getInstance("RSA")
					.generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(publicKey.replaceAll("-----\\w+ PUBLIC KEY-----", "").replaceAll("\\s", ""))));
		} catch (Exception e) {
			throw new IllegalStateException("Failed to load public key", e);
		}
	}
//	@Bean
//	public JwtAuthenticationConverter jwtAuthenticationConverter() {
//		JwtGrantedAuthoritiesConverter grantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();
////		grantedAuthoritiesConverter.setAuthorityPrefix("");  // NO prefix added
////		grantedAuthoritiesConverter.setAuthorityPrefix("ROLE_");  // now in the token role = "role_admin" & "hasRole('role_admin') above the method
////		grantedAuthoritiesConverter.setAuthoritiesClaimName("role"); // your claim name
//
//		JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
//		jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(grantedAuthoritiesConverter);
//		return jwtAuthenticationConverter;
//	}
////	@Bean
////	public JwtAuthenticationConverter jwtAuthenticationConverter2() {
////		JwtGrantedAuthoritiesConverter scopeConverter = new JwtGrantedAuthoritiesConverter();
////		scopeConverter.setAuthoritiesClaimName("scp");           // 🔥 THIS is the fix
////		scopeConverter.setAuthorityPrefix("SCOPE_");              // default, still okay
//
////		so your means to say that by default it will look for the "scope" and
////		add the "SCOPE_" before the values and match but if i create the object of
////		the class JwtGrantedAuthoritiesConverter and call setAuthoritiesClaimName method then
////		i have override the default behaviour of looking for "scope" now it will look
////		for the "scp" and if u find the values in the "scp"
////		then add the prefix "SCOPE_" then add move to the method and check if it is matching
////		Yes, exactly! By default, Spring Security looks for "scope", adds "SCOPE_"
////	prefix, and matches it. If you use JwtGrantedAuthoritiesConverter
////		and call setAuthoritiesClaimName("scp"), it will look for "scp", add "SCOPE_", and then check for matches.
//
//
////		JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
////		converter.setJwtGrantedAuthoritiesConverter(jwt -> {
////			Collection<GrantedAuthority> authorities = new ArrayList<>(scopeConverter.convert(jwt));
//
//			// Add role as authority
////			String role = jwt.getClaimAsString("role");
////			if (role != null) {
////				authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
////			}
//
////			ur means to say that when we are giving
////			role in the jwt then it gets matched with the hasRole
////			spring framework will check if the method is hasRole then
////			there should be ROLE_XXXXXXX  authority must be in the authorities list , it will find then spring framework will remove the ROLE_
////			and get the XXXXXXXX i.e the role_admin or role_user in our case if they gets macthed it work fine
////			and the spring security will tell that by using the
////			authorities.add(new SimpleGrantedAuthority("ROLE_" + role)); lines add ROLE_XXXXXX in  the authorities list
////			with the key "role" and value "ROLE_XXXXXX " and spring framework will detect this and use
////			if we don't 	authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
////			then there will be no key  value gets register in the authoritoes list and hasRole will not work
//
////			Even if your JWT contains:	"role": "ROLE_role_admin"
////			That alone is not enough for Spring Security to enforce @PreAuthorize("hasRole('role_admin')")
//// 					❓Why?
////						Because Spring Security doesn't automatically know that "role" in your JWT should be treated as a GrantedAuthority.
////						Spring only populates authorities from:
////						The default "scope" or "scp" claim (via JwtGrantedAuthoritiesConverter)
////				Custom logic that you write — like:
//// 						String role = jwt.getClaimAsString("role");
////						authorities.add(new SimpleGrantedAuthority(role));
//// 				So even if "role": "ROLE_role_admin" is in your token:
////				That value is just a claim, not an authority.
////				You must explicitly convert it into an authority using:  authorities.add(new SimpleGrantedAuthority(role)); // already includes ROLE_
////              Only then hasRole("role_admin") will work — because Spring will find "ROLE_role_admin" in the authority list.
//// 				✅ Summary (one-liner):
////				Spring doesn't treat JWT claims as authorities unless you explicitly tell it to — by converting them inside your custom JwtAuthenticationConverter.
//// 			it only register the authority what we have given in the scope or scp
////			and take all the values by defualt from this and register them as the authories list
////			but what we have provided in the role will not gets registered as the authority until we explicitly give the instruction by coding by this
//
//
//			// 🔐 JWT Claim Handling in Spring Security:
//			//✅ By default, Spring Security only looks at the scope or scp claim in the JWT.
//			//
//			//✅ It takes the values inside those claims and registers them as GrantedAuthoritys.
//			//
//			//✅ It adds the prefix SCOPE_ by default (unless you override it).
//			//
//			//❌ The role claim (or any other custom claim) is ignored when building authorities — unless you explicitly handle it in code via a custom JwtAuthenticationConverter.
//			// String role = jwt.getClaimAsString("role");
//			//if (role != null) {
//			//    authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
//			//}
//			// To make Spring Security recognize it and let @PreAuthorize("hasRole('role_admin')") work.
//
//
//			// Your statements are correct ✅
//			//
//			//Default behavior
//			//
//			//Spring Security's OAuth2 resource server only uses scope or scp claims to populate authorities by default.
//			//
//			//These values are registered as GrantedAuthority with the SCOPE_ prefix (e.g., scope: read becomes SCOPE_read).
//			//
//			//Role/custom claims
//			//
//			//Any other claim (like role, roles, or custom claims) is ignored unless explicitly configured via a JwtAuthenticationConverter.
//
//
//
////			"i want to find this in the cmd"
//
//
//
//
////			return authorities;
////		});
//
////		return converter;
////	}
//
//










	@Bean
	JwtAuthenticationConverter jwtAuthenticationConverter() {
		JwtAuthenticationConverter converter = new JwtAuthenticationConverter();

    /*
    converter.setJwtGrantedAuthoritiesConverter(jwt -> {
        String role = jwt.getClaimAsString("role"); // or getClaim("roles") if a list
        if (role != null) {
            return List.of(new SimpleGrantedAuthority("ROLE_" + role));
        }
        return Collections.emptyList();
    });
    return converter;
    */

		converter.setJwtGrantedAuthoritiesConverter(jwt -> {
			List<String> authorities = new ArrayList<>();

			// Add role as authority
			String role = jwt.getClaimAsString("role");
			if (role != null) {
				authorities.add("ROLE_" + role);
			}

			// Add permissions as authorities
			List<String> permissions = jwt.getClaimAsStringList("permissions");
			if (permissions != null) {
				permissions.forEach(p -> authorities.add("PERM_" + p.toUpperCase()));
			}

			return authorities.stream()
					.map(SimpleGrantedAuthority::new)
					.collect(Collectors.toList());
		});

		return converter;
	}


}

