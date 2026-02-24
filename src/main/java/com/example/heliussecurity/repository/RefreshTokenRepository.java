package com.example.heliussecurity.repository;

import com.example.heliussecurity.entity.RefreshToken;
import com.example.heliussecurity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByTokenHash(String tokenHash);


}
