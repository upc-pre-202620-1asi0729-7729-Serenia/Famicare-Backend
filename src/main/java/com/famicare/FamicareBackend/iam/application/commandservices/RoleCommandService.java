package com.famicare.FamicareBackend.iam.application.commandservices;

import com.famicare.FamicareBackend.iam.domain.model.commands.SeedRolesCommand;

public interface RoleCommandService {
    void handle(SeedRolesCommand command);
}
