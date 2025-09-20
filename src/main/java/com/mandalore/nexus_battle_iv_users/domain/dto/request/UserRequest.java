package com.mandalore.nexus_battle_iv_users.domain.dto.request;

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
public class UserRequest {
    private String username;
    private String mail;
    private String password;
    private String names;
    private String surnames;
    private String urlAvatar;
    private Set<Long> rolesIds;

    public UserRequest(User user){
        this.username = user.getUsername();
        this.mail = user.getMail();
        this.password = user.getPassword();
        this.names = user.getNames();
        this.surnames = user.getSurnames();
        this.urlAvatar = user.getUrlAvatar();
        this.rolesIds = user.getRoles().stream().map(GameRole::getId).collect(Collectors.toSet());
    }
}
