package com.codeit.note;

import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import com.codeit.note.service.NoteService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.ConfigurableApplicationContext;

import java.time.Clock;
import java.util.Arrays;

@SpringBootApplication
@ConfigurationPropertiesScan
public class NoteApplication {
	public static void main(String[] args) {

		ConfigurableApplicationContext context =
				SpringApplication.run(NoteApplication.class, args);

		System.out.println("사용 중인 저장소: " + context.getBean(NoteRepository.class).getClass().getSimpleName());

		NoteService noteService = context.getBean(NoteService.class);

		System.out.println("시작할 때 노트 수: " + noteService.findAll().size());
		noteService.create("자습 노트", "실행할 때마다 하나씩 늘어납니다");
		System.out.println("저장한 뒤 노트 수: " + noteService.findAll().size());
	}
}
