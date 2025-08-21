package com.example.admin;

//import io.github.bucket4j.Bandwidth;
//import io.github.bucket4j.Bucket;
//import io.github.bucket4j.Refill;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//@Component
//public class RateLimitingFilter extends OncePerRequestFilter {
//
//    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();
//
//    private Bucket createNewBucket() {
//        // Allow 10 requests per minute per client IP
//        Bandwidth limit = Bandwidth.classic(10, Refill.greedy(10, Duration.ofMinutes(1)));
//        return Bucket.builder().addLimit(limit).build();
//    }
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    FilterChain filterChain) throws ServletException, IOException {
//
//        String ip = request.getRemoteAddr();
//
//        Bucket bucket = buckets.computeIfAbsent(ip, k -> createNewBucket());
//
//        if (bucket.tryConsume(1)) {
//            filterChain.doFilter(request, response);
//        } else {
//            response.setStatus(429); // Too Many Requests
//            response.setContentType("application/json");
//            response.getWriter().write("{\"error\": \"Too many requests - rate limit exceeded\"}");
//        }
//    }
//}

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitingFilter2 extends HttpFilter {

    private static final int MAX_REQUESTS = 5;
    private static final int WINDOW_SECONDS = 10;

    // Data per IP: count + window start timestamp
    private final Map<String, ClientRequestInfo> clients = new ConcurrentHashMap<>();

    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {


        System.out.println("in the ratelimiting filter "+ "request.getMethod() = "+request.getMethod());
        String clientIp = request.getRemoteAddr();
        long now = Instant.now().getEpochSecond();

        ClientRequestInfo info = clients.compute(clientIp, (ip, oldInfo) -> {
            if (oldInfo == null || now - oldInfo.windowStart >= WINDOW_SECONDS) {
                // New window
                return new ClientRequestInfo(1, now);
            } else {
                // Same window
                oldInfo.requestCount++;
                return oldInfo;
            }
        });

        int requestsLeft = MAX_REQUESTS - info.requestCount;
        long resetIn = WINDOW_SECONDS - (now - info.windowStart);

        // Set rate limit headers
        response.setHeader("RateLimit-Limit", String.valueOf(MAX_REQUESTS));
        response.setHeader("RateLimit-Remaining", String.valueOf(Math.max(requestsLeft, 0)));
        response.setHeader("RateLimit-Reset", String.valueOf(resetIn));

        if (requestsLeft < 0) {
            // Limit exceeded: respond 429 + Retry-After
            System.out.println("limit exceeds");
            response.setStatus(429);
            response.setHeader("Retry-After", "5");  // Client should wait 5 seconds before retrying
            response.getWriter().write("Too many requests - try again later");
            return;  // Do NOT proceed to the controller
        }
//        System.out.printf("[RateLimitingFilter] %s %s | Thread: %s | Object: %s%n",
//                request.getMethod(),
//                request.getRequestURI(),
//                Thread.currentThread().getName(),
//                System.identityHashCode(this));
        // Proceed normally
        chain.doFilter(request, response);
    }

    private static class ClientRequestInfo {
        int requestCount;
        long windowStart;

        public ClientRequestInfo(int requestCount, long windowStart) {
            this.requestCount = requestCount;
            this.windowStart = windowStart;
        }
    }
}
