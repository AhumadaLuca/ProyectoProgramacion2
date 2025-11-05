package proyecto.utils;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.spec.SecretKeySpec;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtils {

	private static final String SECRET_KEY = "MiClaveSecretaMuyLargaParaFirmarJWT1234567890";
    private static final long EXPIRATION_TIME = 86400000; // 24 horas
    private static final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    public String create(String id, String email) {
        return Jwts.builder()
                .setSubject(email)
                .setId(id)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
    

    public String getKey(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            // 👇 Retorna el campo "jti" (ID del usuario)
            return claims.getId();

        } catch (Exception e) {
            System.out.println("Token inválido o expirado: " + e.getMessage());
            return null;
        }
    }
}