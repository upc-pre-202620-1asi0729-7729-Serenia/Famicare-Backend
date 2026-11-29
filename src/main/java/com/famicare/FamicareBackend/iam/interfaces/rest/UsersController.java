package com.famicare.FamicareBackend.iam.interfaces.rest;

import com.famicare.FamicareBackend.iam.application.queryservices.UserQueryService;
import com.famicare.FamicareBackend.iam.domain.model.queries.GetUserByIdQuery;
import com.famicare.FamicareBackend.iam.interfaces.rest.resources.UserResource;
import com.famicare.FamicareBackend.iam.interfaces.rest.transform.UserResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@RestController
@RequestMapping(value = "/api/v1/users", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Users", description = "Authenticated users query endpoints")
public class UsersController {

    private final UserQueryService userQueryService;
    private final MessageSource messageSource;

    public UsersController(UserQueryService userQueryService, MessageSource messageSource) {
        this.userQueryService = userQueryService;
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
}