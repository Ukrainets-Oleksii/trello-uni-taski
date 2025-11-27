package org.trello.my.trellomy.service;

import org.trello.my.trellomy.model.Task;
import org.trello.my.trellomy.model.dto.CreateTaskRequest;
import org.trello.my.trellomy.model.dto.MoveTaskRequest;
import org.trello.my.trellomy.model.dto.UpdateTaskRequest;

import java.util.List;

public interface TaskService {

    Task createTask(CreateTaskRequest request);

    Task updateTask(String taskId, UpdateTaskRequest request);

    Task getTaskById(String taskId);

    Task moveTask(String taskId, MoveTaskRequest request);

    List<Task> getTasksByList(String listId);

    void deleteTask(String taskId);
}