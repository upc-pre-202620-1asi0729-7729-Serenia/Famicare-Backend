package com.famicare.FamicareBackend.iam.interfaces.rest.transform;

import com.famicare.FamicareBackend.iam.domain.model.commands.SignUpCommand;
import com.famicare.FamicareBackend.iam.interfaces.rest.resources.SignUpResource;

public class SignUpCommandFromResourceAssembler {
    public static SignUpCommand toCommandFromResource(SignUpResource resource) {
        return new SignUpCommand(
                resource.firstName(),
                resource.lastName(),
                resource.birthDate(),
                resource.email(),
                resource.password(),
                resource.roles()
        );
    }
}