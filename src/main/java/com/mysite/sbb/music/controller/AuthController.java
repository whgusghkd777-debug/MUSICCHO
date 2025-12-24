package com.mysite.sbb.music.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AuthController {

    @GetMapping("/api/current-user")
    public Map<String, Object> currentUser(Authentication auth) {
        Map<String, Object> response = new HashMap<>();
        
        // 인증 정보가 있고, 익명 사용자가 아닐 때만 유저 이름을 반환
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName())) {
            response.put("username", auth.getName());
            response.put("isLoggedIn", true);
        } else {
            response.put("username", null);
            response.put("isLoggedIn", false);
        }
        
        return response;
    }
}