package com.clinic.clinic_system.jwt;
import org.springframework.stereotype.Component;
import java.util.HashSet;
import java.util.Set;


@Component
public class TokenBlacklist {

    private final Set<String> blacklistedTokens = new HashSet<>();

    public void addToken(String token) {
        blacklistedTokens.add(token);
    }

    public boolean isBlacklisted(String token) {
        return blacklistedTokens.contains(token);
    }
}