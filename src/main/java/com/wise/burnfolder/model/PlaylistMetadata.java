package com.wise.burnfolder.model;

import java.time.LocalDate;
import java.util.List;

public record PlaylistMetadata(
    String id,
    String title,
    String description,
    LocalDate releaseDate,
    String coverArtKey,
    List<String> songIds
) {}