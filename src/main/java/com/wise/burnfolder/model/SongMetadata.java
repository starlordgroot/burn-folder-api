package com.wise.burnfolder.model;

public record SongMetadata(
    String id,
    String title,
    String artist,
    int durationSeconds,
    String audioKey,
    String artworkKey
) {}