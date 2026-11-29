package com.famicare.FamicareBackend.iam.application.internal.queryservices;

import com.famicare.FamicareBackend.iam.application.queryservices.UserQueryService;
import com.famicare.FamicareBackend.iam.domain.model.aggregates.User;
import com.famicare.FamicareBackend.iam.domain.model.queries.GetUserByEmailQuery;
import com.famicare.FamicareBackend.iam.domain.model.queries.GetUserByIdQuery;
import com.famicare.FamicareBackend.iam.infrastructure.persistence.jpa.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserQueryServiceImpl implements UserQueryService {

    private final UserRepository userRepository;

    public UserQueryServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Optional<User> handle(GetUserByIdQuery query) {
        return userRepository.findById(query.userId());
    }

    @Override
    public Optional<User> handle(GetUserByEmailQuery query) {
        return userRepository.findByEmailValue(query.email().trim().toLowerCase());
    }
}
