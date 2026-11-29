package com.famicare.FamicareBackend.iam.domain.model.commands;

import java.time.LocalDate;

public record UpdateUserCommand(
        Long userId,
        String firstName,
        String lastName,
        LocalDate birthDate,
        String email,
        String password
) {}