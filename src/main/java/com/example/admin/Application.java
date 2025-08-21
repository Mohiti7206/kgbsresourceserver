package com.example.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Base64;
@EntityScan(basePackages = "com.ids.kgbs_commons.entities")
@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);

		String rawPassword = "demo123";
		String hashed = new BCryptPasswordEncoder().encode(rawPassword);
		System.out.println(hashed);

		String pwd = 	new BCryptPasswordEncoder().encode("secret123");
		System.out.println("Pwd = "+pwd);


		System.out.println("-------------------------------------------------------------------");


		String credentials = "demo-client" + ":" + "secret123";
		String base64Encoded = Base64.getEncoder().encodeToString(credentials.getBytes());
		System.out.println("Authorization header: Basic " + base64Encoded);
		System.out.println("-------------------------------------------------------------------");
	}





//	@Bean
//	@Transactional
//	public CommandLineRunner createDefaultUserIfNotExists(UserRepository userRepository, PasswordEncoder passwordEncoder) {
//		return args -> {
//			long count = userRepository.count();
//			if (count == 0) {
//				UserEntity defaultUser = new UserEntity();
//				defaultUser.setUsername("demo1");
//				defaultUser.setPassword(passwordEncoder.encode("password123"));
//				defaultUser.setEnabled(true);
//
//				userRepository.save(defaultUser);
//				System.out.println("✅ Default user 'demo1' created with password 'password123'");
//			} else {
//				System.out.println("ℹ️ Users already exist in the database. No default user created.");
//			}
//		};
//	}
}
// http://localhost:9006/oauth2/authorize?response_type=code&client_id=demo-client&scope=read&redirect_uri=http://localhost:9006/callback&code_challenge=YLWvg3yOVOF4vhnStWXCmVoYHsOvrmZww2S-tZIRVag&code_challenge_method=S256
/*

Code Verifier: TNYl-XdKi55wbx1HNjdeTbhu5XqfO7ZgmiLnBRNnku-7KfLsgJfSuhth5qCy0nAV5YaChcM_J3REqQrQQAubOw
Code Challenge: YLWvg3yOVOF4vhnStWXCmVoYHsOvrmZww2S-tZIRVag


http://localhost:9006/oauth2/authorize?response_type=code
&client_id=demo-client
&scope=read
&redirect_uri=http://127.0.0.1:8080/login/oauth2/code/demo-client
&code_challenge=YLWvg3yOVOF4vhnStWXCmVoYHsOvrmZww2S-tZIRVag
&code_challenge_method=S256



http://localhost:9006/oauth2/authorize?response_type=code&client_id=demo-client&scope=read%20offline_access&redirect_uri=http://localhost:9006/callback&code_challenge=YLWvg3yOVOF4vhnStWXCmVoYHsOvrmZww2S-tZIRVag&code_challenge_method=S256
http://localhost:9006/oauth2/authorize?response_type=code&client_id=demo-client&scope=read offline_access&redirect_uri=http://localhost:9006/callback&code_challenge=YLWvg3yOVOF4vhnStWXCmVoYHsOvrmZww2S-tZIRVag&code_challenge_method=S256


---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
Code Verifier: TNYl-XdKi55wbx1HNjdeTbhu5XqfO7ZgmiLnBRNnku-7KfLsgJfSuhth5qCy0nAV5YaChcM_J3REqQrQQAubOw
Code Challenge: YLWvg3yOVOF4vhnStWXCmVoYHsOvrmZww2S-tZIRVag

http://localhost:9006/oauth2/authorize?response_type=code&client_id=demo-client&scope=read&redirect_uri=http://localhost:9006/callback&code_challenge=YLWvg3yOVOF4vhnStWXCmVoYHsOvrmZww2S-tZIRVag&code_challenge_method=S256
Authorization code received:  ADbaBnJ729QtfWNz6LRKQp5n8Rgu2b4mtTsrnGFFpf7C1mE66DPyawQ4X36-J8gMNo14jvgB6RqW9X9aMHR-503wT9Yut2waMbbz5AeWyiQ2BA9tH4oMkDgoDT6KXVTL

curl --location 'http://localhost:9006/oauth2/token' \
--header 'Content-Type: application/x-www-form-urlencoded' \
--header 'Authorization: Basic ZGVtby1jbGllbnQ6c2VjcmV0MTIz' \
--header 'Cookie: JSESSIONID=45E7843C3B28F387B0EE41295B7E956D' \
--data-urlencode 'grant_type=authorization_code' \
--data-urlencode 'code=0C4qwb2VovW6s82ZBpU4_2Vaubj4XW9u5Upv0_nVumGtG1kSBSog7gRQT2o2yRMiE7ous74B3O8HajzuYU6RtQbmPeIIHKjdGdgUSJ0iGdAB8BzHeOoHZrFgn6aKAw07' \
--data-urlencode 'redirect_uri=http://localhost:9006/callback' \
--data-urlencode 'code_verifier=TNYl-XdKi55wbx1HNjdeTbhu5XqfO7ZgmiLnBRNnku-7KfLsgJfSuhth5qCy0nAV5YaChcM_J3REqQrQQAubOw'


{
    "access_token": "eyJraWQiOiJiZmIxOTQ1OC03M2IzLTRiNmQtYTI3Zi02N2JiNWU0MGFjMTUiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJkZW1vIiwiYXVkIjoiZGVtby1jbGllbnQiLCJuYmYiOjE3NDYxNzY1NTIsInNjb3BlIjpbInJlYWQiXSwiaXNzIjoiaHR0cDovL2xvY2FsaG9zdDo5MDA2IiwiZXhwIjoxNzQ2MTc2ODUyLCJpYXQiOjE3NDYxNzY1NTIsImp0aSI6IjE5ZWY5NjIyLTkwMTAtNDdiYS05MTNhLWJjYWJiOTY3ZjY0NSJ9.NuVu1fStBYQYWZbFXwFWrYwev9DgbNKSN7MUFVMQ9CdlJojJOSAeC11kFwS7Lkm268K6N0OxhdwxKH4H9lj3r17lwSIjnlkn0NKSqzBUSos7bYGgpPc_VUgrXwDw5onaDHAthPmxvv81CHkOMiMCiSZUi4uH_UG1YMZbBnPoy8mau2YiAar_urpJSO1I3qNpYQFgHISiO7glkG5KdY4iNLQP58rEWnXKJNFXaIuQjfrof9gSXufrYnqdX1ZD6SpnYV-OMyLHlzACcxsFZam53INJSztZuwdhaJlFbWoitTio026KS9qrzyv4ASZtaYHiCXotiub5TfeoHhKXs0gDiQ",
    "refresh_token": "spOCPam3MW4yisJQzV9_-nt6xZ15xTY0fywVVgAMSWPfXokPvvYEDREQVXpgtIFnE8Os7HlNjIBFFPfMA3E_q0LgurrYKWUrxIFJRhMuYLrIW24BfKjuI2sGhJ_s6zSR",
    "scope": "read",
    "token_type": "Bearer",
    "expires_in": 300
}




curl --location 'http://localhost:9006/oauth2/token' \
--header 'Content-Type: application/x-www-form-urlencoded' \
--header 'Authorization: Basic ZGVtby1jbGllbnQ6c2VjcmV0MTIz' \
--header 'Cookie: JSESSIONID=45E7843C3B28F387B0EE41295B7E956D' \
--data-urlencode 'grant_type=refresh_token' \
--data-urlencode 'refresh_token=spOCPam3MW4yisJQzV9_-nt6xZ15xTY0fywVVgAMSWPfXokPvvYEDREQVXpgtIFnE8Os7HlNjIBFFPfMA3E_q0LgurrYKWUrxIFJRhMuYLrIW24BfKjuI2sGhJ_s6zSR'


{
    "access_token": "eyJraWQiOiJiZmIxOTQ1OC03M2IzLTRiNmQtYTI3Zi02N2JiNWU0MGFjMTUiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJkZW1vIiwiYXVkIjoiZGVtby1jbGllbnQiLCJuYmYiOjE3NDYxNzY4MTgsInNjb3BlIjpbInJlYWQiXSwiaXNzIjoiaHR0cDovL2xvY2FsaG9zdDo5MDA2IiwiZXhwIjoxNzQ2MTc3MTE4LCJpYXQiOjE3NDYxNzY4MTgsImp0aSI6ImI2OTQ3OTQxLTc1ZGUtNGI3Yi1hZTVlLTJkMjIyOGMwZDM3YyJ9.Q2OTCjd-TN2z7POBpYS50uxSE1CcnBh1UvlyyDhF0FAmfkcWJvVbTvls7Du5PKI-1EE3q26KHzCdDa8ZVDHmeOIHB6kTZD7wa1w0276KODeJ5AFz8-L0tLNBWTux2WKCeXQAAsxaQWYjBN1svH-T-S3DGKidIQO6yQSpa-SuxOFMQJnv6VXOcew25v3CWcJVz6V0uEJMYZffAXpbajzIHsdnAWMnw33VkYexkqApQCyRHxyb-zU1HorNFKGPPUqsrygJx8w4T-4XLRIox6GfUtsfUl5FOwnhFHj-qgMPkJWGaeMQRmQNMnyokNSeq7mBcPYwmCmnTw4grF2o5NXTlw",
    "refresh_token": "spOCPam3MW4yisJQzV9_-nt6xZ15xTY0fywVVgAMSWPfXokPvvYEDREQVXpgtIFnE8Os7HlNjIBFFPfMA3E_q0LgurrYKWUrxIFJRhMuYLrIW24BfKjuI2sGhJ_s6zSR",
    "scope": "read",
    "token_type": "Bearer",
    "expires_in": 300
}
---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------



 */



















/*
// i.e the request from the browser
// http://localhost:9006/oauth2/authorize?response_type=code&client_id=demo-client&scope=read&redirect_uri=http://localhost:9006/callback&code_challenge=YLWvg3yOVOF4vhnStWXCmVoYHsOvrmZww2S-tZIRVag&code_challenge_method=S256
output =
Authorization code received: U_DEATfPQlVruyojyHEsNPLU7xGACznJkwz2yIC_JqanljBTc_4em0qiJcKJEbwoVsdpHZtR-14Giqs49RCw5WODJnvU6XVTEUhJjw4wRdcCduPf23aSBYpasEqU7UkR


// use this code in the postman request as value of the code : U_DEATfPQlVruyojyHEsNPLU7xGACznJkwz2yIC_JqanljBTc_4em0qiJcKJEbwoVsdpHZtR-14Giqs49RCw5WODJnvU6XVTEUhJjw4wRdcCduPf23aSBYpasEqU7UkR




// token request
curl --location 'http://localhost:9006/oauth2/token' \
--header 'Content-Type: application/x-www-form-urlencoded' \
--header 'Authorization: Basic ZGVtby1jbGllbnQ6c2VjcmV0MTIz' \
--header 'Cookie: JSESSIONID=45E7843C3B28F387B0EE41295B7E956D' \
--data-urlencode 'grant_type=authorization_code' \
--data-urlencode 'code=U_DEATfPQlVruyojyHEsNPLU7xGACznJkwz2yIC_JqanljBTc_4em0qiJcKJEbwoVsdpHZtR-14Giqs49RCw5WODJnvU6XVTEUhJjw4wRdcCduPf23aSBYpasEqU7UkR' \
--data-urlencode 'redirect_uri=http://localhost:9006/callback' \
--data-urlencode 'code_verifier=TNYl-XdKi55wbx1HNjdeTbhu5XqfO7ZgmiLnBRNnku-7KfLsgJfSuhth5qCy0nAV5YaChcM_J3REqQrQQAubOw'


// response of the postman request
{
    "access_token": "eyJraWQiOiJhdXRoLXNlcnZlci1rZXkiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJkZW1vMSIsInNjcCI6IlBFUk1fVklFV19EQVNIQk9BUkQgIiwicm9sZSI6InJvbGVfYWRtaW4iLCJ1c2VyX25hbWUiOiJkZW1vMSIsImlzcyI6Imh0dHA6Ly9sb2NhbGhvc3Q6OTAwNiIsImF1ZCI6ImRlbW8tY2xpZW50IiwibmJmIjoxNzUwNjYyODU1LCJzY29wZSI6WyJyZWFkIl0sImV4cCI6MTc1MDY2MzY1NSwiY3VzdG9tX2NsYWltXzEiOiJ2YWx1ZTEiLCJpYXQiOjE3NTA2NjI4NTUsImN1c3RvbV9jbGFpbV8yIjoidmFsdWUyIiwianRpIjoiNGE5N2UxNjMtN2Q4ZC00ZDdiLWJjYWUtOTg0ZjIyODk4NGU2In0.lsOxQ3fF6NtCFChnwJ568OZrGTYSlFiJ6HbYS_BAeqFX18B7sxhmQC8W3jmDSRQ7Nw8-lmPR-2iK5vpKbid3pj1XZ44o5odNT_bqXIJVENiD-g5T1G-qQAYB36Rx2mkMVOcwZ0IJD0kzf2hGTNOfr96p1RREbNuu5KBffd2cOdQDE53RTxjnyKtokUqvGn1b0R3bbVhY8tsep0YRJy17AOCiSVyUR5nLuSCj_vmYV7cHHYSmAHBdT13JJnHDjxlqGcxThpp4uY5pkeTcqBUx-VSM1rPtuO7B7ys4ixZAVtlv-gCSIZc0cNj5GSjkZW89OkMTD6HI9dbjlWbtc1f9Ew",
    "refresh_token": "SnelRiI4dtrUiT9kf1L9QIR-fkwRn7WCcZDsCoRu_xinbnf2V3YpJlhU3ZgoNE9vkNJcYPbxeqbB6Qw7CfLre8oGzeqXTw_1BzDKYEjs1QQ98A6tjzwARmR4hwTE0mRP",
    "full_name": "John Doe",
    "role": "ROLE_role_admin",
    "user_id": "123456",
    "scope": "read",
    "token_type": "Bearer",
    "expires_in": 800
}
 */