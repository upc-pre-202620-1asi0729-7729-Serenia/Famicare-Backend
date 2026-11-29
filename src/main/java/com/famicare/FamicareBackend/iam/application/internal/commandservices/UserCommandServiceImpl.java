package com.famicare.FamicareBackend.iam.application.internal.commandservices;

import com.famicare.FamicareBackend.iam.application.commandservices.IamCommandFailure;
import com.famicare.FamicareBackend.iam.application.commandservices.UserCommandService;
import com.famicare.FamicareBackend.iam.application.outboundservices.HashingService;
import com.famicare.FamicareBackend.iam.application.outboundservices.TokenService;
import com.famicare.FamicareBackend.iam.domain.model.aggregates.User;
import com.famicare.FamicareBackend.iam.domain.model.commands.ResetPasswordCommand;
import com.famicare.FamicareBackend.iam.domain.model.commands.SignInCommand;
import com.famicare.FamicareBackend.iam.domain.model.commands.SignUpCommand;
import com.famicare.FamicareBackend.iam.domain.model.entities.Role;
import com.famicare.FamicareBackend.iam.domain.model.events.UserRegisteredEvent;
import com.famicare.FamicareBackend.iam.domain.model.valueobjects.Roles;
import com.famicare.FamicareBackend.iam.infrastructure.persistence.jpa.RoleRepository;
import com.famicare.FamicareBackend.iam.infrastructure.persistence.jpa.UserRepository;
import com.famicare.FamicareBackend.iam.domain.model.commands.UpdateUserCommand;
import com.famicare.FamicareBackend.shared.application.result.Result;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserCommandServiceImpl implements UserCommandService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final HashingService hashingService;
    private final TokenService tokenService;
    private final ApplicationEventPublisher eventPublisher;

    public UserCommandServiceImpl(UserRepository userRepository,
                                  RoleRepository roleRepository,
                                  HashingService hashingService,
                                  TokenService tokenService,
                                  ApplicationEventPublisher eventPublisher) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.hashingService = hashingService;
        this.tokenService = tokenService;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public Result<User, IamCommandFailure> handle(SignUpCommand command) {
        String normalizedEmail = command.email().trim().toLowerCase();
        if (userRepository.existsByEmailValue(normalizedEmail)) {
            return Result.fallido(new IamCommandFailure.EmailAlreadyExists());
        }

        List<Role> assignedRoles = new ArrayList<>();
        if (command.roles() == null || command.roles().isEmpty()) {
            var defaultRole = roleRepository.findByName(Roles.ROLE_CAREGIVER);
            if (defaultRole.isEmpty()) {
                return Result.fallido(new IamCommandFailure.RoleNotFound());
            }
            assignedRoles.add(defaultRole.get());
        } else {
            for (String roleName : command.roles()) {
                try {
                    Roles parsed = Roles.valueOf(roleName.trim().toUpperCase());
                    var found = roleRepository.findByName(parsed);
                    if (found.isEmpty()) {
                        return Result.fallido(new IamCommandFailure.RoleNotFound());
                    }
                    assignedRoles.add(found.get());
                } catch (IllegalArgumentException ex) {
                    return Result.fallido(new IamCommandFailure.RoleNotFound());
                }
            }
        }

        String encodedPassword = hashingService.encode(command.password());
        var user = new User(
                command.firstName(),
                command.lastName(),
                command.birthDate(),
                normalizedEmail,
                encodedPassword,
                assignedRoles
        );

        var savedUser = userRepository.save(user);
        eventPublisher.publishEvent(new UserRegisteredEvent(
                savedUser.getId(),
                savedUser.getEmail().value(),
                savedUser.getFirstName() + " " + savedUser.getLastName(),
                Instant.now()
        ));

        return Result.logrado(savedUser);
    }

    @Override
    public Result<ImmutablePair<User, String>, IamCommandFailure> handle(SignInCommand command) {
        String normalizedEmail = command.email().trim().toLowerCase();
        var userOpt = userRepository.findByEmailValue(normalizedEmail);
        if (userOpt.isEmpty()) {
            return Result.fallido(new IamCommandFailure.InvalidCredentials());
        }

        var user = userOpt.get();
        if (!hashingService.matches(command.password(), user.getPasswordHash())) {
            return Result.fallido(new IamCommandFailure.InvalidCredentials());
        }

        String token = tokenService.generateToken(user.getEmail().value());
        return Result.logrado(ImmutablePair.of(user, token));
    }

    @Override
    public Result<User, IamCommandFailure> handle(ResetPasswordCommand command) {
        String normalizedEmail = command.email().trim().toLowerCase();
        return userRepository.findByEmailValue(normalizedEmail)
                .<Result<User, IamCommandFailure>>map(Result::logrado)
                .orElseGet(() -> Result.fallido(new IamCommandFailure.UserNotFound()));
    }

    @Override
    @Transactional
    public Result<ImmutablePair<User, String>, IamCommandFailure> handle(UpdateUserCommand command) {
        var userOpt = userRepository.findById(command.userId());
        if (userOpt.isEmpty()) {
            return Result.fallido(new IamCommandFailure.UserNotFound());
        }

        var user = userOpt.get();
        String normalizedEmail = command.email().trim().toLowerCase();

        if (!user.getEmail().value().equals(normalizedEmail)
                && userRepository.existsByEmailValue(normalizedEmail)) {
            return Result.fallido(new IamCommandFailure.EmailAlreadyExists());
        }

        user.updateProfile(
                command.firstName(),
                command.lastName(),
                command.birthDate(),
                normalizedEmail
        );

        if (command.password() != null && !command.password().isBlank()) {
            user.updatePasswordHash(hashingService.encode(command.password()));
        }

        var savedUser = userRepository.save(user);
        String refreshedToken = tokenService.generateToken(savedUser.getEmail().value());
        return Result.logrado(ImmutablePair.of(savedUser, refreshedToken));
    }
}
