package org.example.service;

import org.example.dto.UserRegisterRequestDto;
import org.example.dto.UserRegisterResponseDto;
import org.example.entity.Role;
import org.example.entity.User;
import org.example.repo.RoleRepo;
import org.example.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;

    private RoleRepo roleRepo;

    public AuthService(RoleRepo roleRepo){
        this.roleRepo = roleRepo;
    }



    public UserRegisterResponseDto register(UserRegisterRequestDto userRegisterRequestDto){

        User user = new User();
        user.setUserName(userRegisterRequestDto.getUserName());
        String encoded = passwordEncoder.encode(userRegisterRequestDto.getPassword());
        user.setPassword(encoded);
        user.setEnabled(true);
        Role role = roleRepo.findByName("role_user");
        user.getRoles().add(role);

        userRepo.save(user);

        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();

        userRegisterResponseDto.setUsername(user.getUserName());
        userRegisterResponseDto.setMessage("user created");

        return userRegisterResponseDto;
    }

}
