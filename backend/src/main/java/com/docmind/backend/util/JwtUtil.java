package com.docmind.backend.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
    private final SecretKey key;
    private final long expiration;

    public JwtUtil(@Value("${jwt.secret}") String secret,@Value("${jwt.expiration}") long expiration){
        //将 Base64密钥转换为真正签名密钥
        this.key=Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expiration=expiration;
    }

    /**
     * 根据用户 iD 生成 JWT Token
     */
    public String generateToken(Long userId){
        Date now =new Date();
        Date expireDate=new Date(now.getTime()+expiration);

        return Jwts.builder()
                .subject(String.valueOf(userId))
                .issuedAt(now)
                .expiration(expireDate)
                .signWith(key)
                .compact();

    }

    /**
     * 从 Token 中获取用户 Id
     */
    public Long getUserId(String token){
        Claims claims = parseToken(token);
        return Long.valueOf(claims.getSubject());

    }

    /**
     * 验证 Token 是否有效
     */
    public boolean validateToken(String token){
        try {
            parseToken(token);
            return true;
        }catch(JwtException|IllegalArgumentException e){
            return false;
        }
    }

    /**
     * 解析 Token
     */
    private Claims parseToken(String token){
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
