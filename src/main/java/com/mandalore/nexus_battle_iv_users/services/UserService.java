package com.mandalore.nexus_battle_iv_users.services;

import com.mandalore.nexus_battle_iv_users.domain.User;
import com.mandalore.nexus_battle_iv_users.domain.dto.request.UserRequest;
import com.mandalore.nexus_battle_iv_users.domain.dto.response.UserResponse;
import com.mandalore.nexus_battle_iv_users.domain.exceptions.UserNotFoundException;
import com.mandalore.nexus_battle_iv_users.repository.GameRoleRepository;
import com.mandalore.nexus_battle_iv_users.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
public class UserService {

    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UserRepository userRepository;
    private final GameRoleRepository roleRepository;

    @Autowired
    public UserService(BCryptPasswordEncoder bCryptPasswordEncoder, UserRepository userRepository,
                       GameRoleRepository roleRepository) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public UserResponse registerUser(UserRequest userRequest) {
        userRequest.setPassword(bCryptPasswordEncoder.encode(userRequest.getPassword()));
        User creationalUser = new User(userRequest);
        creationalUser.setRoles(new HashSet<>(roleRepository.findAllById(userRequest.getRolesIds())));
        User savedUser = userRepository.save(creationalUser);
        return new UserResponse(savedUser);
    }

    public UserResponse updateUser(UserRequest userRequest) {
        User creationalUser = new User(userRequest);
        creationalUser.setRoles(new HashSet<>(roleRepository.findAllById(userRequest.getRolesIds())));
        User savedUser = userRepository.save(creationalUser);
        return new UserResponse(savedUser);
    }

    public UserResponse findByUsername(String username) {
        User userFound = userRepository.findByUsername(username).orElseThrow(
                () -> new UserNotFoundException("Usuario no encontrado con el apodo de: " + username)
        );
        return  new UserResponse(userFound);
    }

    public void changeActivation(String username){
        User userFound = userRepository.findByUsername(username).orElseThrow(
                () -> new UserNotFoundException("Usuario no encontrado con el apodo de: " + username)
        );
        userFound.setActive(!userFound.isActive());
        userRepository.save(userFound);
    }
}
