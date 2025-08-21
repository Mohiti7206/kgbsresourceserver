//package com.example.OAuth20;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
//import org.springframework.security.oauth2.core.OAuth2AccessToken;
//import org.springframework.security.oauth2.core.OAuth2RefreshToken;
//import org.springframework.security.oauth2.core.endpoint.OAuth2AccessTokenResponse;
//import org.springframework.security.oauth2.server.authorization.authentication.OAuth2AccessTokenAuthenticationToken;
//import java.io.IOException;
//import java.time.Instant;
//import java.util.HashMap;
//import java.util.Map;
//
//public class CustomTokenResponseHandler implements AuthenticationSuccessHandler {
//
//    private final ObjectMapper objectMapper = new ObjectMapper(); // Jackson mapper
//
//    @Override
//    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
//        OAuth2AccessTokenAuthenticationToken tokenAuthentication = (OAuth2AccessTokenAuthenticationToken) authentication;
//
//        OAuth2AccessToken accessToken = tokenAuthentication.getAccessToken();
//        OAuth2RefreshToken refreshToken = tokenAuthentication.getRefreshToken();
//
//        Map<String, Object> responseData = new HashMap<>();
//        responseData.put("access_token", accessToken.getTokenValue());
//        responseData.put("token_type", accessToken.getTokenType().getValue());
//
//        if (accessToken.getIssuedAt() != null && accessToken.getExpiresAt() != null) {
//            long expiresIn = accessToken.getExpiresAt().getEpochSecond() - accessToken.getIssuedAt().getEpochSecond();
//            responseData.put("expires_in", expiresIn);
//        }
//
//        responseData.put("scope", String.join(" ", accessToken.getScopes()));
//
//        if (refreshToken != null) {
//            responseData.put("refresh_token", refreshToken.getTokenValue());
//        }
//        if (refreshToken != null) {
//            long expiresIn = refreshToken.getExpiresAt().getEpochSecond() - refreshToken.getIssuedAt().getEpochSecond();
//            responseData.put("refresh_token_expiry_time", expiresIn);
//        }
//
//        // ✅ Add custom info
//        responseData.put("user_id", "123456");
//        responseData.put("full_name", "John Doe");
//        responseData.put("role", "ROLE_role_admin");
//
//        // ⛳ Output as JSON
//        response.setContentType("application/json;charset=UTF-8");
//        objectMapper.writeValue(response.getWriter(), responseData);
//    }
//}
