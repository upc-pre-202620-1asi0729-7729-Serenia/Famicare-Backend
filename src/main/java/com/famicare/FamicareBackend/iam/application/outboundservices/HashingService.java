package com.famicare.FamicareBackend.iam.application.outboundservices;

public interface HashingService {
    String encode(CharSequence rawPassword);
    boolean matches(CharSequence rawPassword, String encodedPassword);
}
