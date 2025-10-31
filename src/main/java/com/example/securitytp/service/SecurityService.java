package com.example.securitytp.service;

import com.example.securitytp.entities.AppUser;
import com.example.securitytp.repo.AppUserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of {@link ISecurityService} that delegates to {@link AppUserRepository}.
 */
@Service
@Transactional(readOnly = true)
public class SecurityService implements ISecurityService {

    private final AppUserRepository appUserRepository;

    public SecurityService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @Override
    public AppUser loadUserByUserName(String username) {
        return appUserRepository.findByUsername(username);
    }
}
