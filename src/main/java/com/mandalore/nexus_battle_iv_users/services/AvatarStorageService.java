package com.mandalore.nexus_battle_iv_users.services;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.HttpMethod;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

@Service
public class AvatarStorageService {
    private final Storage storage;
    private final String bucketName = "profile-photo-nexus-battle-iv";

    public AvatarStorageService() throws IOException {
        GoogleCredentials credentials = GoogleCredentials.fromStream(
                new FileInputStream("src/main/resources/keys/nexus-battle-game.json")
        );

        this.storage = StorageOptions.newBuilder()
                .setCredentials(credentials)
                .build()
                .getService();
    }

    public URL generateSignedUploadUrl(String fileName) {
        BlobInfo blobInfo = BlobInfo.newBuilder(bucketName, "avatars/" + fileName).build();

        return storage.signUrl(
                blobInfo,
                15, TimeUnit.MINUTES,
                Storage.SignUrlOption.httpMethod(HttpMethod.PUT),
                Storage.SignUrlOption.withV4Signature()
        );
    }

    public String getPublicUrl(String fileName) {
        return String.format("https://storage.googleapis.com/%s/avatars/%s", bucketName, fileName);
    }
}
