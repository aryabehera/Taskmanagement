package com.ust.personaltaskmanagement.Taskmanagement.service;

import com.ust.personaltaskmanagement.Taskmanagement.model.Task;
import com.ust.personaltaskmanagement.Taskmanagement.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {
    private TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task addTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(long id) {
        return taskRepository.findById(id).orElse(null);
    }

    @Override
    public Task getTaskByStatus(Task.Status status) {
        Optional<Task> task = taskRepository.findAll().stream()
                .filter(t -> t.getStatus() == status)
                .findFirst();
        return task.orElse(null);
    }

    @Override
    public List<Task> overdueTasks(LocalDate dueDate) {
        return taskRepository.findAll().stream()
                .filter(t -> t.getDueDate() != null && t.getDueDate().isBefore(dueDate))
                .collect(Collectors.toList());
    }

    @Override
    public Task updateSpecificTaskById(long id, Task updatedTask) {
        return taskRepository.findById(id)
                .map(existingTask -> {
                    existingTask.setName(updatedTask.getName());
                    existingTask.setDescription(updatedTask.getDescription());
                    existingTask.setDueDate(updatedTask.getDueDate());
                    existingTask.setStatus(updatedTask.getStatus());
                    return taskRepository.save(existingTask);
                })
                .orElse(null);
    }

    @Override
    public void deleteTask(long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public List<Task> sortedTasksByDueDate() {
        return taskRepository.findAll().stream()
                .sorted(Comparator.comparing(Task::getDueDate))
                .collect(Collectors.toList());
    }

    @Override
    public List<Task> retrieveDeletedTasks() {
        // Assuming no soft-delete mechanism exists; return an empty list
        return List.of();
    }
}
