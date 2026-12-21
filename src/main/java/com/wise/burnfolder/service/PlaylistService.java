package com.wise.burnfolder.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.wise.burnfolder.model.Playlist;
import com.wise.burnfolder.model.Song;

@Service
public class PlaylistService {

    public PlaylistService(){
        
    }

    public Playlist getCurrentPlaylist() {

        // Create mock songs
        Song song1 = new Song("001", "The Climb", "Miley Cyrus", 235, null, null);
        Song song2 = new Song("002", "Dreams", "Fleetwood Mac", 257, null, null);
        Song song3 = new Song("003", "Linger", "The Cranberries", 274, null, null);
        Song song4 = new Song("004", "1979", "The Smashing Pumpkins", 266, null, null);
        Song song5 = new Song("005", "Fade Into You", "Mazzy Star", 295, null, null);

        List<Song> songs = List.of(song1, song2, song3, song4, song5);

        // Construct and return a Playlist

        Playlist playlist = new Playlist("001", "First Playlist", "First ever playlist.", null, null, songs);

        return playlist;

    }
}