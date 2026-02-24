
package com.turfbooking.security;
import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.Date;

@Component
public class JwtUtil {

 @Value("${jwt.secret}")
 private String secret;

 public String generateToken(String email, String role){
  return Jwts.builder()
   .setSubject(email)
   .claim("role", role)
   .setIssuedAt(new Date())
   .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*10))
   .signWith(SignatureAlgorithm.HS256, secret)
   .compact();
 }

 public Claims extractAll(String token){
  return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
 }
}
