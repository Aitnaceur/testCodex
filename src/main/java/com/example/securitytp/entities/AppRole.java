package com.example.securitytp.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an application role.
 */
@Entity
@Table(name = "app_roles")
public class AppRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String rolename;

    private String description;

    @ManyToMany(mappedBy = "appRoles")
    private List<AppUser> appUsers = new ArrayList<>();

    public AppRole() {
    }

    public AppRole(String rolename, String description) {
        this.rolename = rolename;
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRolename() {
        return rolename;
    }

    public void setRolename(String rolename) {
        this.rolename = rolename;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<AppUser> getAppUsers() {
        return appUsers;
    }

    public void setAppUsers(List<AppUser> appUsers) {
        this.appUsers = appUsers;
    }
}
