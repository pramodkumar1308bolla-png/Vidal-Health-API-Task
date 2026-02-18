package com.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VidalHealthTaskApplication implements CommandLineRunner {

	private final TaskService taskService;

	public VidalHealthTaskApplication(TaskService taskService) {
		this.taskService = taskService;
	}

	public static void main(String[] args) {
		SpringApplication.run(VidalHealthTaskApplication.class, args);
	}

	@Override
	public void run(String... args) {
		taskService.executeTask();
	}
}
