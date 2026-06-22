package com.itheima.zlz;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import net.minidev.json.JSONUtil;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    @Test
    public void testGenerateJwt(){
        Map<String,Object> dataMap=new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");

        String jwt= Jwts.builder().signWith(SignatureAlgorithm.HS256,"emx6")
                .addClaims(dataMap)
                .setIssuedAt(new Date(System.currentTimeMillis() + 10*1000))
                .compact();
        System.out.println(jwt);
    }
    @Test
    public void testParseJwt(){
        String token="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImlhdCI6MTc4MTQyNTMyNH0.OpJZPS5tAmpzAna_qNRN8N5h3zMpfteGT9Mf8-9BOMQ";
        Claims claims=Jwts.parser()
                .setSigningKey("emx6")
                .parseClaimsJws(token)
                .getBody();
        System.out.println(claims);
    }
}
