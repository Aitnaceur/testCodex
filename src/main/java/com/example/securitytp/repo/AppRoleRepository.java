package com.example.securitytp.repo;

import com.example.securitytp.entities.AppRole;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for {@link AppRole} entities.
 */
public interface AppRoleRepository extends JpaRepository<AppRole, Integer> {
    AppRole findByRolename(String rolename);
}
