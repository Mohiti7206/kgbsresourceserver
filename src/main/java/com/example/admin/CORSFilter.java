package  com.example.admin;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;

import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

//import lombok.extern.slf4j.Slf4j;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
//@Slf4j
public class CORSFilter implements Filter {

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		// TODO Auto-generated method stub
	}

	@Override
	public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
			throws IOException, ServletException {
//		System.out.println("====================== I am called ar service ===========================");
//		HttpServletRequest request = (HttpServletRequest) req;
		HttpServletRequest request = (HttpServletRequest) req;
//		log.debug("Http Method: {}, Locale: {}, Server: {}", request.getMethod(), request.getLocale(),
//				request.getServerName());
		HttpServletResponse response = (HttpServletResponse) res;

		System.out.println("in the cors filter "+ "request.getMethod() = "+request.getMethod());


		response.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
//		response.setHeader("Access-Control-Allow-Origin", "*");
		response.setHeader("Access-Control-Allow-Credentials", "true");
		//comments by Prateek
//		response.setHeader("Access-Control-Allow-Methods", "GET, PUT, POST, DELETE, PATCH");
		response.setHeader("Access-Control-Allow-Methods", "GET, PUT, POST,  PATCH, DELETE, OPTIONS");
		response.setHeader("Access-Control-Max-Age", "3600");
		response.setHeader("Access-Control-Allow-Headers",
				"Access-Control-Allow-Headers, Origin,Accept, X-Requested-With, Content-Type, Access-Control-Request-Method, Access-Control-Request-Headers,X-Access-Token,XKey,Authorization");



		String authHeader = request.getHeader("Authorization");

		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			System.out.println("ok starts with Bearer");
			try {
				String token = authHeader.replace("Bearer ", "").trim();
				SignedJWT signedJWT = SignedJWT.parse(token);

				// Load public key from PEM file
				RSAPublicKey publicKey = loadPublicKey("E:\\ResourceserverExperi\\t1\\ResourceServerCode\\OAuth2.0\\src\\main\\resources\\keys\\public_key.pem");

				// Verify token signature
				boolean signatureValid = signedJWT.verify(new RSASSAVerifier(publicKey));

				if (!signatureValid) {
					System.err.println("❌ Token signature is INVALID!");
					return;
				}

				System.out.println("✅ Token signature is VALID!");

				// Extract claims
				JWTClaimsSet claims = signedJWT.getJWTClaimsSet();
				System.out.println("Subject (sub): " + claims.getSubject());
				System.out.println("Role: " + claims.getStringClaim("role"));
				System.out.println("Issuer (iss): " + claims.getIssuer());
				System.out.println("Audience (aud): " + String.join(",", claims.getAudience()));
				System.out.println("Issued At (iat): " + claims.getIssueTime());
				System.out.println("Not Before (nbf): " + claims.getNotBeforeTime());
				System.out.println("Expires At (exp): " + claims.getExpirationTime());
				System.out.println("Custom Claim 1: " + claims.getStringClaim("custom_claim_1"));
				System.out.println("Custom Claim 2: " + claims.getStringClaim("custom_claim_2"));

				// ✅ NEW: Check Not Before (nbf) and Expiration (exp) against current time
				Instant now = Instant.now();

				if (claims.getNotBeforeTime() != null && claims.getNotBeforeTime().toInstant().isAfter(now)) {
					System.out.println("⏳ Token not valid yet! Not Before (nbf): " + claims.getNotBeforeTime());
					return; // exit early
				}

				if (claims.getExpirationTime() != null && claims.getExpirationTime().toInstant().isBefore(now)) {
//					response.setStatus(401 ); // 🔹 Custom status for expired token
					response.setStatus(498 ); // 🔹 Custom status for expired token
					response.getWriter().write("{\"error\": \"Access token expired\", \"exp\": \"" + claims.getExpirationTime() + "\"}");
					System.out.println("⏰ Token expired! Expires At (exp): " + claims.getExpirationTime());
					return; // exit early
				}

				// ✅ OPTIONAL: Check refresh_token expiry if stored as a claim
				Date refreshExp = claims.getDateClaim("refresh_exp"); // assuming refresh token expiry stored
				if (refreshExp != null && refreshExp.toInstant().isBefore(now)) {
					response.getWriter().write("{\"error\": \"Access token expired\", \"exp\": \"" + claims.getExpirationTime() + "\"}");
					System.out.println("⚠️ Refresh token expired! refresh_exp: " + refreshExp);
				}


			} catch (Exception e) {
				System.err.println("❌ Error parsing/verifying token: " + e.getMessage());
			}
		} else {
			System.out.println("No Bearer token found in Authorization header.");
 		}











//		response.setHeader("Access-Control-Allow-Headers",
//				"Access-Control-Allow-Headers,Accept, Access-Control-Request-Headers,X-Access-Token,XKey,Authorization");
//		System.out.printf("[RateLimitingFilter] %s %s | Thread: %s | Object: %s%n",
//				request.getMethod(),
//				request.getRequestURI(),
//				Thread.currentThread().getName(),
//				System.identityHashCode(this));
		chain.doFilter(req, res);
//		System.out.println("request.getMethod() = "+request.getMethod());

	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
	}



	private static RSAPublicKey loadPublicKey(String filePath) throws Exception {
		StringBuilder keyBuilder = new StringBuilder();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = br.readLine()) != null) {
				if (!line.startsWith("-----")) {
					keyBuilder.append(line);
				}
			}
		}

		byte[] decoded = Base64.getDecoder().decode(keyBuilder.toString());
		X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decoded);
		KeyFactory kf = KeyFactory.getInstance("RSA");
		return (RSAPublicKey) kf.generatePublic(keySpec);
	}

}

