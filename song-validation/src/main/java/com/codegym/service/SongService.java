package com.codegym.service;

import com.codegym.model.Song;

import java.util.List;

public interface SongService {
    Song save(Song song);
    Song update(int id, Song song);
    Song findById(int id);
    List<Song> findAll();
}
