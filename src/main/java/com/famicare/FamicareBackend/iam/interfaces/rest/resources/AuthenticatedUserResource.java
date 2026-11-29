package com.famicare.FamicareBackend.iam.interfaces.rest.resources;

import java.util.List;

public record AuthenticatedUserResource(
        Long id,
        String firstName,
        String lastName,
        String email,
        List<String> roles,
        String token
) {}