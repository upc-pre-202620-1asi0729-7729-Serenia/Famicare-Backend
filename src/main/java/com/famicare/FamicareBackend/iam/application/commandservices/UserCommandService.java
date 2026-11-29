package com.famicare.FamicareBackend.iam.application.commandservices;

import com.famicare.FamicareBackend.iam.domain.model.aggregates.User;
import com.famicare.FamicareBackend.iam.domain.model.commands.ResetPasswordCommand;
import com.famicare.FamicareBackend.iam.domain.model.commands.SignInCommand;
import com.famicare.FamicareBackend.iam.domain.model.commands.SignUpCommand;
import com.famicare.FamicareBackend.iam.domain.model.commands.UpdateUserCommand;
import com.famicare.FamicareBackend.shared.application.result.Result;
import org.apache.commons.lang3.tuple.ImmutablePair;

public interface UserCommandService {
    Result<User, IamCommandFailure> handle(SignUpCommand command);
    Result<ImmutablePair<User, String>, IamCommandFailure> handle(SignInCommand command);
    Result<User, IamCommandFailure> handle(ResetPasswordCommand command);
    Result<ImmutablePair<User, String>, IamCommandFailure> handle(UpdateUserCommand command);
}