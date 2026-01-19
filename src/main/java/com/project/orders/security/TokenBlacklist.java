package com.project.orders.security;

import com.project.orders.model.entity.BlacklistedToken;
import com.project.orders.repository.BlacklistedTokenRepository;
import org.springframework.stereotype.Component;

@Component
public class TokenBlacklist {

    private final BlacklistedTokenRepository repository;

    public TokenBlacklist(BlacklistedTokenRepository repository) {
        this.repository = repository;
    }

    public void blacklist(String token) {
        BlacklistedToken bt = new BlacklistedToken();
        bt.setToken(token);
        repository.save(bt);
    }

    public boolean isBlacklisted(String token) {
        return repository.existsByToken(token);
    }
}
