package com.example.MyAwesomeMusicLibrary.service;

import com.example.MyAwesomeMusicLibrary.model.FavoriteAlbum;

import java.util.List;

public interface FavoriteAlbumService {

    List<FavoriteAlbum> findAll(String username);
}
