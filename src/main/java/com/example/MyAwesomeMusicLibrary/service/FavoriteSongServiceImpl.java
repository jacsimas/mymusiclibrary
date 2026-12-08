package com.example.MyAwesomeMusicLibrary.service;

import com.example.MyAwesomeMusicLibrary.MyAwesomeMusicLibraryApplication;
import com.example.MyAwesomeMusicLibrary.model.FavoriteSong;
import com.example.MyAwesomeMusicLibrary.model.Song;
import com.example.MyAwesomeMusicLibrary.repository.FavoriteSongRepository;
import com.example.MyAwesomeMusicLibrary.repository.LoginRepository;
import com.example.MyAwesomeMusicLibrary.repository.SongRepository;
import com.example.MyAwesomeMusicLibrary.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FavoriteSongServiceImpl
        implements FavoriteSongService {

    private final FavoriteSongRepository favoriteSongRepository;
    private final SongRepository songRepository;
    private final LoginRepository loginRepository;

    public FavoriteSongServiceImpl(
            FavoriteSongRepository favoriteSongRepository,
            SongRepository songRepository,
            LoginRepository loginRepository) {

        this.favoriteSongRepository = favoriteSongRepository;
        this.songRepository = songRepository;
        this.loginRepository = loginRepository;
    }

    private Integer getUserId(String username) {

        return loginRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"))
                .getUser_id();
    }

    @Override
    public List<FavoriteSong> findAll(String username) {

        return favoriteSongRepository.findByUserId(
                getUserId(username));
    }

    @Override
    public void saveFavSong(String username, Integer songId) {

        Integer userId = getUserId(username);

        if (!songRepository.existsById(songId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Song not found");
        }

        if (favoriteSongRepository
                .existsByUserIdAndSongId(userId, songId)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Song already in favorites");
        }

        FavoriteSong favoriteSong = new FavoriteSong();

        favoriteSong.setUserId(userId);
        favoriteSong.setSongId(songId);

        favoriteSongRepository.save(favoriteSong);
    }
}
