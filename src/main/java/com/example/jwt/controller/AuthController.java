package com.example.jwt.controller;

import com.example.jwt.repo.UserRepo;
import com.example.jwt.service.RefreshTokenService;
import com.example.jwt.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager am;

    @Autowired
    private JwtUtil util;

    @Autowired
    private RefreshTokenService rts;

    @Autowired
    private UserRepo repo;

    @Autowired
    private PasswordEncoder enc;

    @PostMapping("/register")
    public Map<String,String> register(@RequestBody Map<String,String> req){
        var u = new com.example.jwt.entity.AppUser();
        u.setUsername(req.get("username"));
        u.setPassword(enc.encode(req.get("password")));
        u.setRoles(Set.of("ROLE_USER"));
        repo.save(u);
        return Map.of("status","created");
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody Map<String,String> req){
        am.authenticate(new UsernamePasswordAuthenticationToken(req.get("username"), req.get("password")));
        var token = util.generateToken(req.get("username"));
        var refresh = rts.create(req.get("username"));
        return Map.of("accessToken", token, "refreshToken", refresh.getToken());
    }

    @PostMapping("/refresh")
    public Map<String,String> refresh(@RequestBody Map<String,String> req){
        var user = rts.validate(req.get("refreshToken"));
        return Map.of("accessToken", util.generateToken(user));
    }
}
