package com.site.portfolio.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<ProductUser, Long>
{
    Optional<ProductUser> findByUsername(String username);
}
