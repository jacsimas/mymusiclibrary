package com.example.MyAwesomeMusicLibrary.repository;

import com.example.MyAwesomeMusicLibrary.model.Album;
import com.example.MyAwesomeMusicLibrary.model.FavoriteSong;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FavoriteSongRepository extends JpaRepository<FavoriteSong, Integer> {

    FavoriteSong findByUserIdAndSongId(Integer userId, Integer songId);

    List<FavoriteSong> findByUserId(Integer userId);

    boolean existsByUserIdAndSongId(
            Integer userId,
            Integer songId
    );

}
