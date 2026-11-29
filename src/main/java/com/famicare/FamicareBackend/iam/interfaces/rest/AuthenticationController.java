package com.famicare.FamicareBackend.iam.interfaces.rest;

import com.famicare.FamicareBackend.iam.application.commandservices.IamCommandFailure;
import com.famicare.FamicareBackend.iam.application.commandservices.UserCommandService;
import com.famicare.FamicareBackend.iam.domain.model.commands.ResetPasswordCommand;
import com.famicare.FamicareBackend.iam.interfaces.rest.resources.*;
import com.famicare.FamicareBackend.iam.interfaces.rest.transform.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/v1/authentication", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Authentication", description = "Sign-up, sign-in and password recovery endpoints")
public class AuthenticationController {

    private final UserCommandService userCommandService;
    private final MessageSource messageSource;

    public AuthenticationController(UserCommandService userCommandService, MessageSource messageSource) {
        this.userCommandService = userCommandService;
        this.messageSource = messageSource;
    }

    @Operation(summary = "Register a new caregiver user account")
    @PostMapping(value = "/sign-up", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UserResource> signUp(@Valid @RequestBody SignUpResource resource, Locale locale) {
        var command = SignUpCommandFromResourceAssembler.toCommandFromResource(resource);
        var user = userCommandService.handle(command).fold(
                u -> u,
                failure -> {
                    throw new ResponseStatusException(statusOf(failure), message(failure.messageKey(), locale));
                });
        var body = UserResourceFromEntityAssembler.toResourceFromEntity(user);
        return ResponseEntity.created(URI.create("/api/v1/users/" + body.id())).body(body);
    }

    @Operation(summary = "Authenticate user and issue JWT bearer token")
    @PostMapping(value = "/sign-in", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AuthenticatedUserResource> signIn(@Valid @RequestBody SignInResource resource, Locale locale) {
        var command = SignInCommandFromResourceAssembler.toCommandFromResource(resource);
        var authPair = userCommandService.handle(command).fold(
                pair -> pair,
                failure -> {
                    throw new ResponseStatusException(statusOf(failure), message(failure.messageKey(), locale));
                });
        var body = AuthenticatedUserResourceFromEntityAssembler.toResourceFromEntity(
                authPair.getLeft(), authPair.getRight());
        return ResponseEntity.ok(body);
    }

    @Operation(summary = "Request password recovery instructions")
    @PostMapping(value = "/reset-password", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> resetPassword(
            @Valid @RequestBody ResetPasswordResource resource, Locale locale) {
        userCommandService.handle(new ResetPasswordCommand(resource.email())).fold(
                u -> u,
                failure -> {
                    throw new ResponseStatusException(statusOf(failure), message(failure.messageKey(), locale));
                });
        return ResponseEntity.ok(Map.of(
                "message",
                "Si el e-mail está registrado, recibirás instrucciones para restablecer tu contraseña."
        ));
    }

    private HttpStatus statusOf(IamCommandFailure failure) {
        if (failure instanceof IamCommandFailure.InvalidCredentials) {
            return HttpStatus.UNAUTHORIZED;
        }
        if (failure instanceof IamCommandFailure.EmailAlreadyExists) {
            return HttpStatus.CONFLICT;
        }
        if (failure instanceof IamCommandFailure.UserNotFound) {
            return HttpStatus.NOT_FOUND;
        }
        return HttpStatus.BAD_REQUEST;
    }

    private String message(String key, Locale locale) {
        return messageSource.getMessage(key, null, key, locale);
    }
}