package com.famicare.FamicareBackend.iam.interfaces.rest.transform;

import com.famicare.FamicareBackend.iam.domain.model.commands.UpdateUserCommand;
import com.famicare.FamicareBackend.iam.interfaces.rest.resources.UpdateUserResource;

public class UpdateUserCommandFromResourceAssembler {
    public static UpdateUserCommand toCommandFromResource(Long userId, UpdateUserResource resource) {
        return new UpdateUserCommand(
                userId,
                resource.firstName(),
                resource.lastName(),
                resource.birthDate(),
                resource.email(),
                resource.password()
        );
    }
}