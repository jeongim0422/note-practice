package com.codeit.note.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;

@ConfigurationProperties(prefix="note.repository")
public record NoteRepositoryProperties(
        String type,
        String fileDirectory
) {

}
