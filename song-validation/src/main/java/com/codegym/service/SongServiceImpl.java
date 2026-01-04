package com.codegym.service;

import com.codegym.model.Song;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SongServiceImpl implements SongService {

    private final Map<Integer, Song> store = new LinkedHashMap<>();
    private int seq = 1;

    @Override
    public Song save(Song song) {
        int id = seq++;
        song.setId(id);
        store.put(id, song);
        return song;
    }

    @Override
    public Song update(int id, Song song) {
        if (store.containsKey(id)) {
            song.setId(id);
            store.put(id, song);
            return song;
        }
        return null;
    }

    @Override
    public Song findById(int id) {
        return store.get(id);
    }

    @Override
    public List<Song> findAll() {
        return new ArrayList<>(store.values());
    }
}
