package com.example.MyAwesomeMusicLibrary.service;

import com.example.MyAwesomeMusicLibrary.MyAwesomeMusicLibraryApplication;
import com.example.MyAwesomeMusicLibrary.mapper.SongMapper;
import com.example.MyAwesomeMusicLibrary.model.Song;
import com.example.MyAwesomeMusicLibrary.modelDTO.response.SongResponseDTO;
import com.example.MyAwesomeMusicLibrary.repository.SongRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;


@Service
@Transactional
public class SongServiceImpl implements SongService {


    final Logger log = LoggerFactory.getLogger(MyAwesomeMusicLibraryApplication.class);

    SongRepository songRepository;

    public SongServiceImpl(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    @Override
    public List<Song> showAll() {

        return songRepository.findAll();

    }

    @Override
    public String addNewSong(Song song) {

        String songTitle = song.getTitle();
        Integer artist_id = song.getArtistId();

        boolean result = checkIfSongExists(songTitle, artist_id);
        if (!result) {
            songRepository.save(song);
            return "Song added successfully";
        } else return "Song already exists. Song wasn't added";
    }

    @Override
    public boolean checkIfSongExists(String songTitle, Integer artist_id) {

        log.info("printing -- {} , {}", songTitle, artist_id);

        if (songRepository.findByTitleAndArtistId(songTitle, artist_id) != null) {
            return true;
        }
        ;
        return false;
    }

    @Override
    public List<Song> songsByArtist(int id) {
        return songRepository.findByArtistId(id);
    }

    @Override
    public String updateSong(Song song) {

        Integer songId = song.getSong_id();
        String songTitle = song.getTitle();

        if (songRepository.findById(songId).isPresent()) {
            songRepository.save(song);
            return songTitle + " song info was updated! ";
        } else return songTitle + " could not be found ";
    }

    @Override
    public String updateSongTitle(Song song) {

        Song existingSong = getSongById(song.getSong_id());

        if (song.getTitle() == null ||
                song.getTitle().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Title is required");
        }

        existingSong.setTitle(song.getTitle());

        return "Song title updated successfully";
    }

    @Override
    public List<Song> songsByTitle(String title) {
        return songRepository.findByTitle(title);
    }


    @Override
    public Song getSongById(Integer songId) {

        return songRepository.findById(songId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Song not found"));
    }

    @Override
    public SongResponseDTO getSongByIdUsesDto(Integer songId) {

        return SongMapper.toDto(getSongById(songId));
    }

    @Override
    public void deleteSongbyId(Integer id) {
        songRepository.deleteById(id);
    }

}
