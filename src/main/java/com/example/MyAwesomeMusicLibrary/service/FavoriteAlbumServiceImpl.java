package com.example.MyAwesomeMusicLibrary.service;

import com.example.MyAwesomeMusicLibrary.MyAwesomeMusicLibraryApplication;
import com.example.MyAwesomeMusicLibrary.model.FavoriteAlbum;
import com.example.MyAwesomeMusicLibrary.repository.FavoriteAlbumRepository;
import com.example.MyAwesomeMusicLibrary.repository.LoginRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class FavoriteAlbumServiceImpl
        implements FavoriteAlbumService {

    private final FavoriteAlbumRepository favoriteAlbumRepository;
    private final LoginRepository loginRepository;

    public FavoriteAlbumServiceImpl(
            FavoriteAlbumRepository favoriteAlbumRepository,
            LoginRepository loginRepository) {

        this.favoriteAlbumRepository = favoriteAlbumRepository;
        this.loginRepository = loginRepository;
    }

    @Override
    public List<FavoriteAlbum> findAll(String username) {

        Integer userId = loginRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"))
                .getUser_id();

        return favoriteAlbumRepository.findByUserId(userId);
    }
}