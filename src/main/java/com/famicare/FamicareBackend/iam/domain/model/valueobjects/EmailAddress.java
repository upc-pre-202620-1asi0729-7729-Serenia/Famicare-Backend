package com.famicare.FamicareBackend.iam.domain.model.valueobjects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record EmailAddress(
        @Column(name = "email", nullable = false, unique = true, length = 150)
        String value
) {
    public EmailAddress {
        if (value == null || value.isBlank() || !value.contains("@")) {
            throw new IllegalArgumentException("iam.error.email.invalid");
        }
        value = value.trim().toLowerCase();
    }
}
