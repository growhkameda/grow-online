package com.example.githandson.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.githandson.model.Task;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private final List<Task> tasks = new ArrayList<>();
	private final AtomicLong idGenerator = new AtomicLong(1);

	public TaskController() {
		tasks.add(new Task(idGenerator.getAndIncrement(), "Git をインストールする", true));
		tasks.add(new Task(idGenerator.getAndIncrement(), "リポジトリを clone する", false));
		tasks.add(new Task(idGenerator.getAndIncrement(), "最初のコミットを作る", false));
	}

	@GetMapping
	public List<Task> getAllTasks() {
		String s;
		
		return tasks;
	}

	@GetMapping("/{id}")
	public Task getTask(@PathVariable Long id) {
		return tasks.stream()
				.filter(task -> task.getId().equals(id))
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Task not found: " + id));
	}

	@PostMapping
	public Task createTask(@RequestBody Task request) {
		Task task = new Task(idGenerator.getAndIncrement(), request.getTitle(), false);
		tasks.add(task);
		return task;
	}

}
