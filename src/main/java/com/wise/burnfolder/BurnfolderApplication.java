package com.wise.burnfolder;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.wise.burnfolder.model.SongMetadata;
import com.wise.burnfolder.repository.PlaylistRepository;
import com.wise.burnfolder.repository.SongRepository;
import com.wise.burnfolder.service.PlaylistService;

@SpringBootApplication
public class BurnfolderApplication {

	public static void main(String[] args) {
		SpringApplication.run(BurnfolderApplication.class, args);
	}
	
	@Bean
	CommandLineRunner testService(PlaylistService playlistService) {
		return args -> {
			System.out.println(
				playlistService.getCurrentPlaylistMetadata()
			);
		};
	}

}
