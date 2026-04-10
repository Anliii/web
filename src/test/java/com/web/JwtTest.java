package com.web;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.junit.jupiter.api.Test;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtTest {
    
    // 定义密钥（实际项目中应该放在配置文件或环境变量中）
    private static final SecretKey KEY = Keys.hmacShaKeyFor("12345678901234567890123456789012".getBytes());
    
    @Test
    public void testJwt() {
        // 生成安全的密钥（至少256位）
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", "admin");
        claims.put("name", "管理员");
        String token = Jwts.builder()
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(KEY)
                .compact();
        System.out.println("生成的Token: " + token);
    }
    
    @Test
    public void testParseJwt() {
        // 先创建一个token（实际场景中应该从前端传入）
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", "admin");
        claims.put("name", "管理员");
        String token = Jwts.builder()
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(KEY)
                .compact();
        
        // 解析Token
        Claims parsedClaims = Jwts.parser()
                .verifyWith(KEY)          // 使用相同的密钥验证签名
                .build()
                .parseSignedClaims(token) // 解析签名后的claims
                .getPayload();            // 获取payload（claims内容）
        
        // 输出解析结果
        System.out.println("解析Token结果:");
        System.out.println("username: " + parsedClaims.get("username"));
        System.out.println("name: " + parsedClaims.get("name"));
        System.out.println("expiration: " + parsedClaims.getExpiration());
    }
}
