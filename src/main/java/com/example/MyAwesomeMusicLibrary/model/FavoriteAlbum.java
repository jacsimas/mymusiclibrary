package com.example.MyAwesomeMusicLibrary.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "favorite_albums",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_favorite_album",
                        columnNames = {"user_id", "album_id"}
                )
        }
)public class FavoriteAlbum {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer favoriteId;
    @Column(name = "user_id", nullable = false)
    private Integer userId;
    @Column(name = "album_id", nullable = false)
    private Integer albumId;

    public FavoriteAlbum() {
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

    public Integer getAlbumId() {
        return albumId;
    }

    public void setAlbumId(Integer albumId) {
        this.albumId = albumId;
    }
}
