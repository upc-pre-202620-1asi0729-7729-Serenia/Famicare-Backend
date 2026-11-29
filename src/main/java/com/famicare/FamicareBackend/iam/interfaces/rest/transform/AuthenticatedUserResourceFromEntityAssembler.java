package com.famicare.FamicareBackend.iam.interfaces.rest.transform;

import com.famicare.FamicareBackend.iam.domain.model.aggregates.User;
import com.famicare.FamicareBackend.iam.domain.model.entities.Role;
import com.famicare.FamicareBackend.iam.interfaces.rest.resources.AuthenticatedUserResource;

public class AuthenticatedUserResourceFromEntityAssembler {
    public static AuthenticatedUserResource toResourceFromEntity(User entity, String token) {
        var roles = entity.getRoles().stream().map(Role::getStringName).toList();
        return new AuthenticatedUserResource(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail().value(),
                roles,
                token
        );
    }
}