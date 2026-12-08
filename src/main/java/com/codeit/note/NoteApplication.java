package com.codeit.note;

import com.codeit.note.domain.Note;
import com.codeit.note.service.NoteService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.time.Clock;
import java.util.Arrays;

@SpringBootApplication
public class NoteApplication {
	public static void main(String[] args) {

		ConfigurableApplicationContext context =
				SpringApplication.run(NoteApplication.class, args);

		NoteService noteService = context.getBean(NoteService.class);

		Note note1 = noteService.create("오늘 배운 것", "Bean은 컨테이너가 관리하는 객체");
		noteService.create("내일 할 것", "생성자 주입 복습");

		System.out.println("[노트 목록] "+ noteService.findAll().size() + "개");
		System.out.println("첫 노트 조회: " + noteService.find(note1.getId()));

		NoteService noteService2 = context.getBean(NoteService.class);

		System.out.println("같은 객체인가? " + (noteService == noteService2));

		Arrays.stream(context.getBeanDefinitionNames())
				.filter(name -> name.toLowerCase().contains("note"))
				.forEach(name -> System.out.println("Bean 이름: " + name));
		System.out.println("Clock Bean: " + context.getBean(Clock.class));

	}
}
