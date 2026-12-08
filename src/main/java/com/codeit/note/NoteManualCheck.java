package com.codeit.note;

import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import com.codeit.note.repository.jcf.JcfNoteRepository;
import com.codeit.note.service.NoteService;
import com.codeit.note.service.basic.BasicNoteService;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;

public class NoteManualCheck {

    public static void main(String[] args){

        Clock fixedClock = Clock.fixed(Instant.parse("2026-12-08T08:00:00Z"), ZoneOffset.UTC);
        NoteService noteService = new BasicNoteService(new JcfNoteRepository(), fixedClock);

        Note note = noteService.create("시각 고정", "Stub Clock");

        System.out.println("CreatedAt: " + note.getCreatedAt());
        System.out.println("고정한 시각과 같은가? " + (note.getCreatedAt() == fixedClock.millis()));
    }
}
