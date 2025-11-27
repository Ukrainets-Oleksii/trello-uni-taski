package org.trello.my.trellomy.contreller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.trello.my.trellomy.model.Task;
import org.trello.my.trellomy.model.dto.CreateTaskRequest;
import org.trello.my.trellomy.model.dto.MoveTaskRequest;
import org.trello.my.trellomy.model.dto.UpdateTaskRequest;
import org.trello.my.trellomy.service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public Task createTask(@RequestBody CreateTaskRequest request) {
        return taskService.createTask(request);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable String id, @RequestBody UpdateTaskRequest request) {
        return taskService.updateTask(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) {
        taskService.deleteTask(id);
    }

    @PostMapping("/{id}/move")
    public Task moveTask(@PathVariable String id, @RequestBody MoveTaskRequest request) {
        return taskService.moveTask(id, request);
    }

    @GetMapping("/list/{listId}")
    public List<Task> getTasksByList(@PathVariable String listId) {
        return taskService.getTasksByList(listId);
    }
}