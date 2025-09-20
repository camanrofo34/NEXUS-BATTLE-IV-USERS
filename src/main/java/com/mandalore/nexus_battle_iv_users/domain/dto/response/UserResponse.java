package com.mandalore.nexus_battle_iv_users.domain.dto.response;

import com.mandalore.nexus_battle_iv_users.domain.GameRole;
import com.mandalore.nexus_battle_iv_users.domain.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;
import java.util.stream.Collectors;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserResponse {
    private String username;
    private String mail;
    private String names;
    private String surnames;
    private String urlAvatar;
    private Set<String> roles;
    private boolean isActive;


    public UserResponse(User user) {
        this.username = user.getUsername();
        this.mail = user.getMail();
        this.names = user.getNames();
        this.surnames = user.getSurnames();
        this.urlAvatar = user.getUrlAvatar();
        this.roles = user.getRoles().stream().map(GameRole::getRoleName).collect(Collectors.toSet());
        this.isActive = user.isActive();
    }
}
