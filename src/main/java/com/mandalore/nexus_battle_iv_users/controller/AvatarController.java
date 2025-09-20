package com.mandalore.nexus_battle_iv_users.controller;

import com.mandalore.nexus_battle_iv_users.services.AvatarStorageService;
import com.mandalore.nexus_battle_iv_users.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.net.URL;
import java.util.Map;

@RestController
@RequestMapping("/api/users/avatar")
public class AvatarController {

    private final AvatarStorageService avatarStorageService;

    @Autowired
    public AvatarController(AvatarStorageService avatarStorageService) {
        this.avatarStorageService = avatarStorageService;
    }

    @PostMapping("/upload-url")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> getUploadUrl(@RequestParam String username, @RequestParam String extension) {
        String fileName = username + "-" + System.currentTimeMillis() + "." + extension;
        URL signedUrl = avatarStorageService.generateSignedUploadUrl(fileName);
        return Map.of(
                "uploadUrl", signedUrl.toString(),
                "publicUrl", avatarStorageService.getPublicUrl(fileName)
        );
    }
}
