package com.famicare.FamicareBackend.iam.application.queryservices;

import com.famicare.FamicareBackend.iam.domain.model.aggregates.User;
import com.famicare.FamicareBackend.iam.domain.model.queries.GetUserByEmailQuery;
import com.famicare.FamicareBackend.iam.domain.model.queries.GetUserByIdQuery;

import java.util.Optional;

public interface UserQueryService {
    Optional<User> handle(GetUserByIdQuery query);
    Optional<User> handle(GetUserByEmailQuery query);
}
