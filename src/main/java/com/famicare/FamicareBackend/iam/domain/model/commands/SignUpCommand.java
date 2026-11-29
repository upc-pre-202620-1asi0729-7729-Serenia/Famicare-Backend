package com.famicare.FamicareBackend.iam.domain.model.commands;

import java.time.LocalDate;
import java.util.List;

public record SignUpCommand(
        String firstName,
        String lastName,
        LocalDate birthDate,
        String email,
        String password,
        List<String> roles
) {}
