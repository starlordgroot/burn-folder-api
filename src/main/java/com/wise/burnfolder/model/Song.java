package com.wise.burnfolder.model;

public final class Song {
    
    private final String id;
    private final String title;
    private final String artist;
    private final int durationSeconds;
    private final String audioUrl;
    private final String artworkUrl;

    public Song(String id, String title, String artist, int durationSeconds, String audioUrl, String artworkUrl){
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
        this.audioUrl = audioUrl;
        this.artworkUrl = artworkUrl;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }


    public int getDurationSeconds() {
        return durationSeconds;
    }


    public String getAudioUrl() {
        return audioUrl;
    }


    public String getArtworkUrl() {
        return artworkUrl;
    }


}
