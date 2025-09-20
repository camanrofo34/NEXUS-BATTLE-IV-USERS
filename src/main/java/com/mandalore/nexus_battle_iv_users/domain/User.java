package com.mandalore.nexus_battle_iv_users.domain;

import com.mandalore.nexus_battle_iv_users.domain.dto.request.UserRequest;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String mail;

    @Column(nullable = false)
    private String password;

    @Column
    private String names;

    @Column
    private String surnames;

    @Column
    private String urlAvatar;

    @Column
    private boolean isActive = true;

    @ManyToMany
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<GameRole> roles;


    public User(UserRequest userRequest) {
        this.username = userRequest.getUsername();
        this.mail = userRequest.getMail();
        this.password = userRequest.getPassword();
        this.names = userRequest.getNames();
        this.surnames = userRequest.getSurnames();
        this.urlAvatar = userRequest.getUrlAvatar();
    }
}
