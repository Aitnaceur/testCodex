package com.example.securitytp;

import com.example.securitytp.entities.AppRole;
import com.example.securitytp.entities.AppUser;
import com.example.securitytp.repo.AppRoleRepository;
import com.example.securitytp.repo.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Entry point for the Spring Security TP5 sample application.
 */
@SpringBootApplication
public class SecurityTpApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecurityTpApplication.class, args);
    }

    /**
     * Seeds the database with users and roles required for the TP.
     */
    @Bean
    CommandLineRunner seedData(AppRoleRepository appRoleRepository,
                               AppUserRepository appUserRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            AppRole userRole = appRoleRepository.findByRolename("USER");
            if (userRole == null) {
                userRole = appRoleRepository.save(new AppRole("USER", "Standard user role"));
            }

            AppRole adminRole = appRoleRepository.findByRolename("ADMIN");
            if (adminRole == null) {
                adminRole = appRoleRepository.save(new AppRole("ADMIN", "Administrator role"));
            }

            if (appUserRepository.findByUsername("user1") == null) {
                AppUser user = new AppUser("user1", passwordEncoder.encode("user"));
                user.getAppRoles().add(userRole);
                appUserRepository.save(user);
            }

            if (appUserRepository.findByUsername("admin1") == null) {
                AppUser admin = new AppUser("admin1", passwordEncoder.encode("admin1"));
                admin.getAppRoles().add(userRole);
                admin.getAppRoles().add(adminRole);
                appUserRepository.save(admin);
            }
        };
    }
}
