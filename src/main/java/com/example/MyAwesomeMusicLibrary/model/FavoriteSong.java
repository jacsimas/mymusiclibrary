package com.example.MyAwesomeMusicLibrary.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "favorite_songs",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_favorite_song",
                        columnNames = {"user_id", "song_id"}
                )
        }
)
public class FavoriteSong {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer favoriteId;
    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "song_id", nullable = false)
    private Integer songId;

    public FavoriteSong() {
    }

    public Integer getFavoriteId() {
        return favoriteId;
    }

    public void setFavoriteId(Integer favoriteId) {
        this.favoriteId = favoriteId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getSongId() {
        return songId;
    }

    public void setSongId(Integer songId) {
        this.songId = songId;
    }
}