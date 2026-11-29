package com.famicare.FamicareBackend.iam.interfaces.rest.transform;

import com.famicare.FamicareBackend.iam.domain.model.aggregates.User;
import com.famicare.FamicareBackend.iam.domain.model.entities.Role;
import com.famicare.FamicareBackend.iam.interfaces.rest.resources.UserResource;

public class UserResourceFromEntityAssembler {
    public static UserResource toResourceFromEntity(User entity) {
        var roles = entity.getRoles().stream().map(Role::getStringName).toList();
        return new UserResource(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getBirthDate(),
                entity.getEmail().value(),
                roles
        );
    }
}