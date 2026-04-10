package com.web.utils;

import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

/**
 * JWT工具类
 * 用于生成和解析JWT令牌
 */
public class JwtUtils {
    
    // JWT密钥（至少256位，即32个字符）
    // 实际项目中应该从配置文件读取
    private static final String SECRET = "12345678901234567890123456789012";
    
    // 密钥对象
    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes());
    
    // Token过期时间（默认24小时，单位：毫秒）
    private static final long EXPIRATION = 1000 * 60 * 60 * 24;
    
    /**
     * 生成JWT令牌
     * @param claims 自定义声明数据
     * @return JWT令牌字符串
     */
    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(KEY)
                .compact();
    }
    
    /**
     * 生成JWT令牌（自定义过期时间）
     * @param claims 自定义声明数据
     * @param expiration 过期时间（毫秒）
     * @return JWT令牌字符串
     */
    public static String generateToken(Map<String, Object> claims, long expiration) {
        return Jwts.builder()
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(KEY)
                .compact();
    }
    
    /**
     * 解析JWT令牌
     * @param token JWT令牌字符串
     * @return Claims对象
     */
    public static Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    
    /**
     * 验证JWT令牌是否有效
     * @param token JWT令牌字符串
     * @return true-有效，false-无效
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * 获取Token中的指定声明
     * @param token JWT令牌字符串
     * @param key 声明的key
     * @return 声明的值
     */
    public static Object getClaim(String token, String key) {
        Claims claims = parseToken(token);
        return claims.get(key);
    }
    
    /**
     * 获取Token过期时间
     * @param token JWT令牌字符串
     * @return 过期时间
     */
    public static Date getExpiration(String token) {
        Claims claims = parseToken(token);
        return claims.getExpiration();
    }
    
    /**
     * 判断Token是否过期
     * @param token JWT令牌字符串
     * @return true-已过期，false-未过期
     */
    public static boolean isExpired(String token) {
        Date expiration = getExpiration(token);
        return expiration.before(new Date());
    }
}