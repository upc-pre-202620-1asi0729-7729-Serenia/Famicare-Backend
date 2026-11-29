package com.famicare.FamicareBackend.iam.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record SignUpResource(
        @Schema(example = "Valeria", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(max = 100)
        String firstName,

        @Schema(example = "Ríos", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(max = 100)
        String lastName,

        @Schema(example = "1988-06-14", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull @Past
        LocalDate birthDate,

        @Schema(example = "valeria.rios@email.com", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Email @Size(max = 150)
        String email,

        @Schema(example = "FamiCare2026!", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 6, max = 100)
        String password,

        @Schema(example = "[\"ROLE_CAREGIVER\"]")
        List<String> roles
) {}