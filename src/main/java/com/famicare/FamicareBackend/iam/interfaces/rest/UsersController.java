package com.famicare.FamicareBackend.iam.interfaces.rest;

import com.famicare.FamicareBackend.iam.application.commandservices.IamCommandFailure;
import com.famicare.FamicareBackend.iam.application.commandservices.UserCommandService;
import com.famicare.FamicareBackend.iam.application.queryservices.UserQueryService;
import com.famicare.FamicareBackend.iam.domain.model.queries.GetUserByIdQuery;
import com.famicare.FamicareBackend.iam.interfaces.rest.resources.AuthenticatedUserResource;
import com.famicare.FamicareBackend.iam.interfaces.rest.resources.UpdateUserResource;
import com.famicare.FamicareBackend.iam.interfaces.rest.resources.UserResource;
import com.famicare.FamicareBackend.iam.interfaces.rest.transform.AuthenticatedUserResourceFromEntityAssembler;
import com.famicare.FamicareBackend.iam.interfaces.rest.transform.UpdateUserCommandFromResourceAssembler;
import com.famicare.FamicareBackend.iam.interfaces.rest.transform.UserResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@RestController
@RequestMapping(value = "/api/v1/users", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Users", description = "Authenticated users query and profile management endpoints")
public class UsersController {

    private final UserQueryService userQueryService;
    private final UserCommandService userCommandService;
    private final MessageSource messageSource;

    public UsersController(UserQueryService userQueryService,
                           UserCommandService userCommandService,
                           MessageSource messageSource) {
        this.userQueryService = userQueryService;
        this.userCommandService = userCommandService;
        this.messageSource = messageSource;
    }

    @Operation(summary = "Get user profile by id")
    @GetMapping("/{userId}")
    public ResponseEntity<UserResource> getById(@PathVariable Long userId, Locale locale) {
        var user = userQueryService.handle(new GetUserByIdQuery(userId))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        messageSource.getMessage("iam.error.user.notFound", null, "iam.error.user.notFound", locale)));
        return ResponseEntity.ok(UserResourceFromEntityAssembler.toResourceFromEntity(user));
    }

    @Operation(summary = "Update authenticated user profile details")
    @PutMapping(value = "/{userId}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AuthenticatedUserResource> updateProfile(
            @PathVariable Long userId,
            @Valid @RequestBody UpdateUserResource resource,
            @AuthenticationPrincipal UserDetails principal,
            Locale locale) {
        var existing = userQueryService.handle(new GetUserByIdQuery(userId))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        messageSource.getMessage("iam.error.user.notFound", null, "iam.error.user.notFound", locale)));

        boolean isAdmin = principal != null && principal.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (principal != null && !isAdmin
                && !existing.getEmail().value().equalsIgnoreCase(principal.getUsername())) {
            throw new AccessDeniedException("Access Denied");
        }

        var command = UpdateUserCommandFromResourceAssembler.toCommandFromResource(userId, resource);
        var updatedPair = userCommandService.handle(command).fold(
                pair -> pair,
                failure -> {
                    HttpStatus status = failure instanceof IamCommandFailure.EmailAlreadyExists
                            ? HttpStatus.CONFLICT
                            : failure instanceof IamCommandFailure.UserNotFound
                            ? HttpStatus.NOT_FOUND
                            : HttpStatus.BAD_REQUEST;
                    String msg = messageSource.getMessage(failure.messageKey(), null, failure.messageKey(), locale);
                    throw new ResponseStatusException(status, msg);
                });

        var body = AuthenticatedUserResourceFromEntityAssembler.toResourceFromEntity(
                updatedPair.getLeft(), updatedPair.getRight());
        return ResponseEntity.ok(body);
    }
}