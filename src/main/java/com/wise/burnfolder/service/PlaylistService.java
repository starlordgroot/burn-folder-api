package com.wise.burnfolder.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.wise.burnfolder.repository.SongRepository;
import com.wise.burnfolder.model.Playlist;
import com.wise.burnfolder.model.PlaylistMetadata;
import com.wise.burnfolder.model.Song;
import com.wise.burnfolder.model.SongMetadata;
import com.wise.burnfolder.repository.PlaylistRepository;

@Service
public class PlaylistService {

    private final SongRepository songRepository;
    private final PlaylistRepository playlistRepository;

    private final MediaService mediaService;

    
    public PlaylistService(
            SongRepository songRepository,
            PlaylistRepository playlistRepository,
            MediaService mediaService) {

        this.songRepository = songRepository;
        this.playlistRepository = playlistRepository;
        this.mediaService = mediaService;
    }

    public Playlist getCurrentPlaylist() {

        PlaylistMetadata metadata = getCurrentPlaylistMetadata();

        if (metadata == null) {
            return null;
        }

        List<SongMetadata> songMetadata = getPlaylistSongs(metadata);

        List<Song> songs = songMetadata.stream()
        .map(this::toSong)
        .toList();
        Playlist currentPlaylist = new Playlist(metadata.id(), metadata.title(), metadata.description(),
        metadata.releaseDate(), metadata.coverArtKey(), songs);

        return currentPlaylist;

    }

    private Song toSong(SongMetadata songMetadata){
        return new Song(songMetadata.id(),songMetadata.title(),
        songMetadata.artist(), songMetadata.durationSeconds(), mediaService.generateMediaUrl(songMetadata.audioKey()),songMetadata.artworkKey());
    }

    private PlaylistMetadata getCurrentPlaylistMetadata() {

        // Finding the most recently released playlist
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

    private List<SongMetadata> getPlaylistSongs(PlaylistMetadata playlist) {

        Map<String, SongMetadata> songMap = getSongMap();

        List<SongMetadata> playlistSongs = new ArrayList<>();

        // Your implementation
        List<String> playlistSongIds = playlist.songIds();

        for(String songId : playlistSongIds){
            if(songMap.containsKey(songId)){
                playlistSongs.add(songMap.get(songId));
            }
        }

        return playlistSongs;
    }

    private Map<String, SongMetadata> getSongMap() {

        List<SongMetadata> songs = songRepository.getSongCatalog();

        Map<String, SongMetadata> songMap = new HashMap<>();

        // Your implementation
        for(SongMetadata song : songs){
            songMap.put(song.id(), song);
        }

        return songMap;

    }

    private boolean isUnreleased(PlaylistMetadata playlist) {
        return playlist.releaseDate().isAfter(LocalDate.now());
    }

}