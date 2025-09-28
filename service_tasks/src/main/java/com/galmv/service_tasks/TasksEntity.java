package com.galmv.service_tasks;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "Task")
@Table(name = "task")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TasksEntity {
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  @Column(name="title")
  private String title;
  @Column(name="email")
  private String email;
  @Column(name="due_date")
  private LocalDateTime dueDate;
  @Column(name="notified")
  private boolean notified;

  public TasksEntity(TaskRequest request) {
    this.setTitle(request.title());
    this.setEmail(request.email());
    this.setDueDate(request.dueDate());
    this.setNotified(request.notified());
  }
}
