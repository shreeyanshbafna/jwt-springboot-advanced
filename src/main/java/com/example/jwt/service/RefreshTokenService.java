package com.example.jwt.service;

import com.example.jwt.entity.RefreshToken;
import com.example.jwt.repo.RefreshTokenRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepo repo;

    public RefreshToken create(String username) {
        var rt = new RefreshToken();
        rt.setUsername(username);
        rt.setToken(UUID.randomUUID().toString());
        rt.setExpiry(Instant.now().plusSeconds(60 * 60 * 24));
        return repo.save(rt);
    }

    public String validate(String token) {
        var rt = repo.findByToken(token).orElseThrow();
        if (rt.getExpiry().isBefore(Instant.now()))
            throw new RuntimeException("Expired");
        return rt.getUsername();
    }
}
