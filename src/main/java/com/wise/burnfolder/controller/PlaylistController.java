package com.wise.burnfolder.controller;

import java.time.LocalDate;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wise.burnfolder.model.Playlist;
import com.wise.burnfolder.service.PlaylistService;

@RestController
@RequestMapping("/api/v1/playlists")
public class PlaylistController {

    private PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
    this.playlistService = playlistService;
    }

    @GetMapping("/current")
    public Playlist getCurrentPlaylist() {
        return playlistService.getCurrentPlaylist();
    }

    @GetMapping
    public Playlist getAllPlaylistsAvailable(){
        return null;
    }

    @GetMapping("/{id}")
    public Playlist getPlaylistById(@PathVariable("id") String id){
        return null;
    }
    
}
