package com.famicare.FamicareBackend.iam.application.commandservices;

public sealed interface IamCommandFailure {
    String messageKey();

    record EmailAlreadyExists() implements IamCommandFailure {
        @Override
        public String messageKey() { return "iam.error.email.duplicate"; }
    }

    record InvalidCredentials() implements IamCommandFailure {
        @Override
        public String messageKey() { return "iam.error.credentials.invalid"; }
    }

    record UserNotFound() implements IamCommandFailure {
        @Override
        public String messageKey() { return "iam.error.user.notFound"; }
    }

    record RoleNotFound() implements IamCommandFailure {
        @Override
        public String messageKey() { return "iam.error.role.notFound"; }
    }
}
