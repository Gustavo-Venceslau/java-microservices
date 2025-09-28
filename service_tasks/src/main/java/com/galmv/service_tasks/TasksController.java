package com.galmv.service_tasks;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;


@RestController
@RequestMapping("/tasks")
@Slf4j
public class TasksController {
  private final TasksRepository tasksRepository;

  public TasksController(TasksRepository tasksRepository) {
    this.tasksRepository = tasksRepository;
  }

  @PostMapping
  public ResponseEntity<TasksEntity> createTask(@RequestBody TaskRequest request) {
    TasksEntity task = new TasksEntity(request);
    log.info(request.toString());
    return ResponseEntity.ok(this.tasksRepository.save(task));
  }

}
