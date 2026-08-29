package com.expensetracker.auth_service.repository;


import com.expensetracker.auth_service.entities.RefreshToken;
import com.expensetracker.auth_service.entities.UserInfo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends CrudRepository<RefreshToken, Integer>
{
    Optional<RefreshToken> findByToken(String token);

    Optional<RefreshToken> findByUserInfo(UserInfo userInfoExtracted);
}