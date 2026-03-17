package com.example.demo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    private List<Task> tasks = new ArrayList<>();

    public TaskController() {

        // Pending
        tasks.add(new Task("t1", "Task 1", "PENDING"));
        tasks.add(new Task("t2", "Task 2", "PENDING"));
        tasks.add(new Task("t5", "Task 5", "PENDING"));

        // In Process
        tasks.add(new Task("t4", "Task 4", "IN_PROCESS"));
        tasks.add(new Task("t6", "Task 6", "IN_PROCESS"));
        tasks.add(new Task("t8", "Task 8", "IN_PROCESS"));

        // Completed
        tasks.add(new Task("t3", "Task 3", "COMPLETED"));
        tasks.add(new Task("t7", "Task 7", "COMPLETED"));
    }

    // GET all tasks
    @GetMapping("/tasks")
    public List<Task> getAllTasks() {
        return tasks;
    }

    // GET task by id
    @GetMapping("/tasks/{id}")
    public Task getTaskById(@PathVariable String id) {
        for (Task t : tasks) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    // GET tasks by status
    @GetMapping("/tasks/status/{status}")
    public List<Task> getByStatus(@PathVariable String status) {
        List<Task> result = new ArrayList<>();

        for (Task t : tasks) {
            if (t.getStatus().equalsIgnoreCase(status)) {
                result.add(t);
            }
        }

        return result;
    }

    // POST add task
    @PostMapping("/tasks")
    public Task addTask(@RequestBody Task task) {
        tasks.add(task);
        return task;
    }

    // DELETE task
    @DeleteMapping("/tasks/{id}")
    public String deleteTask(@PathVariable String id) {

        Iterator<Task> iterator = tasks.iterator();

        while (iterator.hasNext()) {
            Task t = iterator.next();

            if (t.getId().equals(id)) {
                iterator.remove();
                return "Task deleted successfully";
            }
        }

        return "Task not found";
    }
}