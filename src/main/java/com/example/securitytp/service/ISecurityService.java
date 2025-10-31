package com.example.securitytp.service;

import com.example.securitytp.entities.AppUser;

/**
 * Declares the contract for retrieving application users.
 */
public interface ISecurityService {
    AppUser loadUserByUserName(String username);
}
