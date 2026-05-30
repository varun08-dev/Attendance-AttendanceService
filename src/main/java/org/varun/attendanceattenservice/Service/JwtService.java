package org.varun.attendanceattenservice.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

   @Value("${jwt.secret_key}")
    private String SECRET;

   @Value("${jwt.exipry}")
   private  int expiry;

    public Claims extractPayload(String token){
        return Jwts.parser()
                .verifyWith(getSigninKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getSubject(String token){
        Claims claims = extractPayload(token);
        return claims.getSubject();
    }

    public boolean isExpired(String token) {
        Claims claims = extractPayload(token);
        return claims.getExpiration().before(new Date(System.currentTimeMillis()));
    }

    public boolean isValid(String token, String email){
        Claims claims = extractPayload(token);
        return (isExpired(token)&&claims.getSubject().equals(email));
    }


    public SecretKey getSigninKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }
}
