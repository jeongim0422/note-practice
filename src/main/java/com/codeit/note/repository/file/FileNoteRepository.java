package com.codeit.note.repository.file;

import com.codeit.note.config.NoteRepositoryProperties;
import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

@ConditionalOnProperty(name="note.repository.type", havingValue = "file")
@Repository
@RequiredArgsConstructor
public class FileNoteRepository implements NoteRepository {

    private final NoteRepositoryProperties noteRepositoryProperties;
    Path directory;

    @PostConstruct
    void init() throws IOException{
        directory = Path.of(noteRepositoryProperties.fileDirectory());
        Files.createDirectories(directory);
    }

    private Path pathOf(UUID id){
        return directory.resolve(id + ".ser");
    }

    @Override
    public Note save(Note note) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                Files.newOutputStream(pathOf(note.getId()))
        )){
            oos.writeObject(note);
            return note;
        } catch (IOException e){
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Optional<Note> findById(UUID id) {
        Path path = pathOf(id);
        return Files.exists(path) ? Optional.of(read(path)) : Optional.empty();
    }

    @Override
    public List<Note> findALL() {

        try (Stream<Path> paths = Files.list(directory)){
            return paths.filter(p -> p.toString().endsWith(".ser"))
                    .map(this::read)
                    .toList();

        } catch (IOException e){
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void deleteById(UUID id) {
        try{
            Files.deleteIfExists(pathOf(id));
        } catch (IOException e){
            throw new UncheckedIOException(e);
        }
    }

    public Note read(Path path){
        try(ObjectInputStream ois = new ObjectInputStream(
                Files.newInputStream(path)
        )){
            return (Note) ois.readObject();

        } catch(IOException e){
            throw new UncheckedIOException(e);
        } catch(ClassNotFoundException e){
            throw new IllegalArgumentException(e);
        }
    }
}
