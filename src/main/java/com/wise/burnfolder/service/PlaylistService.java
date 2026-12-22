package com.wise.burnfolder.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.wise.burnfolder.repository.SongRepository;
import com.wise.burnfolder.model.PlaylistMetadata;
import com.wise.burnfolder.model.SongMetadata;
import com.wise.burnfolder.repository.PlaylistRepository;

@Service
public class PlaylistService {

    private final SongRepository songRepository;
    private final PlaylistRepository playlistRepository;

    
    public PlaylistService(
            SongRepository songRepository,
            PlaylistRepository playlistRepository) {

        this.songRepository = songRepository;
        this.playlistRepository = playlistRepository;
    }

    public PlaylistMetadata getCurrentPlaylistMetadata() {

        // Find the most recently released playlist
        List<PlaylistMetadata> playlistCatalogList = playlistRepository.getPlaylistCatalog();

        PlaylistMetadata currentlySpinning = null;

        for (PlaylistMetadata playlist : playlistCatalogList) {
            if (isUnreleased(playlist)) {
                continue;
            }
            if (currentlySpinning == null) {
                currentlySpinning = playlist;
            } else if (currentlySpinning.releaseDate()
                    .isBefore(playlist.releaseDate())) {
                currentlySpinning = playlist;
            }
        }

        return currentlySpinning;

    }

    private Map<String, SongMetadata> getSongMap() {

        List<SongMetadata> songs = songRepository.getSongCatalog();

        Map<String, SongMetadata> songMap = new HashMap<>();

        // Your implementation
        

        return songMap;

    }

    private boolean isUnreleased(PlaylistMetadata playlist) {
        return playlist.releaseDate().isAfter(LocalDate.now());
    }

}