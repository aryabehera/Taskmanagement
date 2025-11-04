package com.ust.personaltaskmanagement.Taskmanagement.service;

import com.ust.personaltaskmanagement.Taskmanagement.model.Task;

import java.time.LocalDate;
import java.util.List;

public interface TaskService {
    Task addTask(Task task);
    List<Task> getAllTasks();
    Task getTaskById(long id);
    Task getTaskByStatus(Task.Status status);
    List<Task> overdueTasks(LocalDate dueDate);
    Task updateSpecificTaskById(long id, Task updatedTask);
    void deleteTask(long id);
    List<Task> sortedTasksByDueDate();
    List<Task> retrieveDeletedTasks();
}
