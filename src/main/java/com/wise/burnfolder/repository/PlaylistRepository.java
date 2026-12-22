package com.wise.burnfolder.repository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;

import java.util.List;

import tools.jackson.databind.json.JsonMapper;
import tools.jackson.core.type.TypeReference;

import com.wise.burnfolder.model.PlaylistMetadata;

@Repository
public class PlaylistRepository {

    private final S3Client s3Client;
    private final String bucketName;
    private final JsonMapper jsonMapper;

    public PlaylistRepository(
            S3Client s3Client,
            @Value("${burnfolder.s3.bucket-name}") String bucketName, JsonMapper jsonMapper) {

        this.s3Client = s3Client;
        this.bucketName = bucketName;
        this.jsonMapper = jsonMapper;
    }

    public List<PlaylistMetadata> getPlaylistCatalog() {

        GetObjectRequest request = GetObjectRequest.builder()
                .bucket(bucketName)
                .key("playlists/catalog.json")
                .build();

        String json = s3Client.getObjectAsBytes(request).asUtf8String();

        return jsonMapper.readValue(
            json,
            new TypeReference<List<PlaylistMetadata>>() {}
        );

    }

}