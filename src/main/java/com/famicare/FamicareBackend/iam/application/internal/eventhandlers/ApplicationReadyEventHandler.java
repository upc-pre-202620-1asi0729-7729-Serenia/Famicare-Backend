package com.famicare.FamicareBackend.iam.application.internal.eventhandlers;

import com.famicare.FamicareBackend.iam.application.commandservices.RoleCommandService;
import com.famicare.FamicareBackend.iam.domain.model.commands.SeedRolesCommand;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ApplicationReadyEventHandler {

    private final RoleCommandService roleCommandService;

    public ApplicationReadyEventHandler(RoleCommandService roleCommandService) {
        this.roleCommandService = roleCommandService;
    }

    @EventListener
    public void on(ApplicationReadyEvent event) {
        roleCommandService.handle(new SeedRolesCommand());
    }
}
