package com.famicare.FamicareBackend.iam.interfaces.rest.resources;

import java.time.LocalDate;
import java.util.List;

public record UserResource(
        Long id,
        String firstName,
        String lastName,
        LocalDate birthDate,
        String email,
        List<String> roles
) {}