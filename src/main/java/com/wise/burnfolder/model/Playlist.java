package com.wise.burnfolder.model;

import java.time.LocalDate;
import java.util.List;

public class Playlist {

    private final String id;
    private final String title;
    private final String description;
    private final LocalDate releaseDate;
    private final String coverArtUrl;
    private final List<Song> songs;

    public Playlist(String id, String title, String description, LocalDate releaseDate,
                    String coverArtUrl, List<Song> songs) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.releaseDate = releaseDate;
        this.coverArtUrl = coverArtUrl;
        this.songs = List.copyOf(songs);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public String getCoverArtUrl() {
        return coverArtUrl;
    }

    public List<Song> getSongs() {
        return songs;
    }
}
