package org.example.service;

import org.example.entity.Role;
import org.example.repo.RoleRepo;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private RoleRepo roleRepo;

    public RoleService(RoleRepo roleRepo){
        this.roleRepo = roleRepo;
    }

    public void addRole(Role role){
        roleRepo.save(role);
    }
}
