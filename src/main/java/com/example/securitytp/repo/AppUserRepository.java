package com.example.securitytp.repo;

import com.example.securitytp.entities.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for {@link AppUser} entities.
 */
public interface AppUserRepository extends JpaRepository<AppUser, Integer> {
    AppUser findByUsername(String username);
}
