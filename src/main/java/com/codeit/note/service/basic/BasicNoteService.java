package com.codeit.note.service.basic;

import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import com.codeit.note.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BasicNoteService implements NoteService {

    private final NoteRepository noteRepository;
    private static final Logger LOGGER = LoggerFactory.getLogger(BasicNoteService.class);
    private final Clock clock;

    @Override
    public Note create(String title, String content) {
        LOGGER.debug("노트 저장을 시작합니다. 제목: {}", title);
        Note note = noteRepository.save(new Note(title, content, Instant.now(clock)));
        LOGGER.info("노트를 저장했습니다. {}", note);
        return note;
    }

    @Override
    public Note find(UUID id) {
       return noteRepository.findById(id)
               .orElseThrow(() -> new NoSuchElementException("노트가 없습니다: " + id));
    }

    @Override
    public List<Note> findAll() {
        return noteRepository.findALL();
    }

    @Override
    public void delete(UUID id) {
        noteRepository.deleteById(id);
    }
}
