package com.example.securitytp.service;

import com.example.securitytp.entities.AppRole;
import com.example.securitytp.entities.AppUser;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Custom {@link UserDetailsService} that maps {@link AppUser} entities to Spring Security users.
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final ISecurityService securityService;

    public UserDetailsServiceImpl(ISecurityService securityService) {
        this.securityService = securityService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser appUser = securityService.loadUserByUserName(username);
        if (appUser == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        List<SimpleGrantedAuthority> authorities = appUser.getAppRoles()
                .stream()
                .map(AppRole::getRolename)
                .map(roleName -> new SimpleGrantedAuthority("ROLE_" + roleName))
                .toList();
        return new User(appUser.getUsername(), appUser.getPassword(), authorities);
    }
}
