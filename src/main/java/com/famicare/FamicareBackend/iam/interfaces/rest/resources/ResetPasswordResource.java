package com.famicare.FamicareBackend.iam.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ResetPasswordResource(
        @Schema(example = "valeria.rios@email.com", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Email
        String email
) {}