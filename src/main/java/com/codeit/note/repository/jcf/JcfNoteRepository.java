package com.codeit.note.repository.jcf;

import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.*;

@ConditionalOnProperty(name="note.repository.type", havingValue = "jcf", matchIfMissing = true)
@Repository
public class JcfNoteRepository implements NoteRepository {

    HashMap<UUID, Note> data = new HashMap<>();

    @Override
    public Note save(Note note) {
        return data.put(note.getId(), note);
    }

    @Override
    public Optional<Note> findById(UUID id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Note> findALL() {
        return new ArrayList<>(data.values());
    }

    @Override
    public void deleteById(UUID id) {
        data.remove(id);
    }
}
