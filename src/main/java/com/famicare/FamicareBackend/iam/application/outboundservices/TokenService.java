package com.famicare.FamicareBackend.iam.application.outboundservices;

public interface TokenService {
    String generateToken(String username);
    String getUsernameFromToken(String token);
    boolean validateToken(String token);
}