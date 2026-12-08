package com.example.MyAwesomeMusicLibrary;

import com.example.MyAwesomeMusicLibrary.model.Song;
import com.example.MyAwesomeMusicLibrary.repository.SongRepository;
import com.example.MyAwesomeMusicLibrary.service.SongServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class SongServiceImplTests {

    private SongRepository repository;
    private SongServiceImpl service;

    @BeforeEach
    void setUp() {
        repository = mock(SongRepository.class);
        service = new SongServiceImpl(repository);
    }

    @Test
    void shouldReturnSongById() {

        Song song = new Song();
        song.setSongId(1);
        song.setTitle("Let It Rock");

        when(repository.findById(1))
                .thenReturn(Optional.of(song));

        Song result = service.getSongById(1);

        assertEquals("Let It Rock", result.getTitle());

        verify(repository).findById(1);
    }

    @Test
    void shouldThrowExceptionWhenSongDoesNotExist() {

        when(repository.findById(99))
                .thenReturn(Optional.empty());

        ResponseStatusException exception =
                assertThrows(
                        ResponseStatusException.class,
                        () -> service.getSongById(99));

        assertEquals(
                HttpStatus.NOT_FOUND,
                exception.getStatusCode());
    }
}
