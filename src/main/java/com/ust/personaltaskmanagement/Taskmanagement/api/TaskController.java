package com.ust.personaltaskmanagement.Taskmanagement.api;

import com.ust.personaltaskmanagement.Taskmanagement.model.Task;
import com.ust.personaltaskmanagement.Taskmanagement.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }


    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }


    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable long id) {
        return taskService.getTaskById(id);
    }


    @PostMapping
    public Task addTask(@RequestBody Task task) {
        return taskService.addTask(task);
    }


    @PutMapping("/{id}")
    public Task updateTask(@PathVariable long id, @RequestBody Task updatedTask) {
        return taskService.updateSpecificTaskById(id, updatedTask);
    }


    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable long id) {
        taskService.deleteTask(id);
    }


    @GetMapping("/status/{status}")
    public Task getTaskByStatus(@PathVariable Task.Status status) {
        return taskService.getTaskByStatus(status);
    }


    @GetMapping("/overdue")
    public List<Task> overdueTasks(@RequestParam("date") String date) {
        LocalDate dueDate = LocalDate.parse(date);
        return taskService.overdueTasks(dueDate);
    }


    @GetMapping("/sort")
    public List<Task> sortedTasksByDueDate() {
        return taskService.sortedTasksByDueDate();
    }


    @GetMapping("/deleted")
    public List<Task> retrieveDeletedTasks() {
        return taskService.retrieveDeletedTasks();
    }
}
