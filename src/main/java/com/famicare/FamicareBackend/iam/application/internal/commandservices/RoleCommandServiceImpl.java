package com.famicare.FamicareBackend.iam.application.internal.commandservices;

import com.famicare.FamicareBackend.iam.application.commandservices.RoleCommandService;
import com.famicare.FamicareBackend.iam.domain.model.commands.SeedRolesCommand;
import com.famicare.FamicareBackend.iam.domain.model.entities.Role;
import com.famicare.FamicareBackend.iam.domain.model.valueobjects.Roles;
import com.famicare.FamicareBackend.iam.infrastructure.persistence.jpa.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class RoleCommandServiceImpl implements RoleCommandService {

    private final RoleRepository roleRepository;

    public RoleCommandServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void handle(SeedRolesCommand command) {
        Arrays.stream(Roles.values()).forEach(role -> {
            if (!roleRepository.existsByName(role)) {
                roleRepository.save(new Role(role));
            }
        });
    }
}
