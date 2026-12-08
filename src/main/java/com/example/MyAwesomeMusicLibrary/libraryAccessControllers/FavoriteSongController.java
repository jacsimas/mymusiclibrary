package com.example.MyAwesomeMusicLibrary.libraryAccessControllers;

import com.example.MyAwesomeMusicLibrary.model.FavoriteSong;
import com.example.MyAwesomeMusicLibrary.service.FavoriteSongService;
import com.example.MyAwesomeMusicLibrary.service.FavoriteSongServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/api/favorite-songs")
public class FavoriteSongController {

    private final FavoriteSongService favoriteSongService;

    public FavoriteSongController(
            FavoriteSongService favoriteSongService) {

        this.favoriteSongService = favoriteSongService;
    }

    @GetMapping("/list")
    public List<FavoriteSong> getFavoriteSongs(
            Authentication authentication) {

        return favoriteSongService.findAll(
                authentication.getName());
    }

    @PostMapping("/add-to-favorites")
    @ResponseStatus(HttpStatus.CREATED)
    public void addToFavorites(
            @RequestBody FavoriteSongRequest request,
            Authentication authentication) {

        if (request.songId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Song ID is required");
        }

        favoriteSongService.saveFavSong(
                authentication.getName(),
                request.songId());
    }

    public record FavoriteSongRequest(Integer songId) {}
}
