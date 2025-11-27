package org.trello.my.trellomy.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.trello.my.trellomy.exception.NotFoundException;
import org.trello.my.trellomy.model.Task;
import org.trello.my.trellomy.model.dto.CreateTaskRequest;
import org.trello.my.trellomy.model.dto.MoveTaskRequest;
import org.trello.my.trellomy.model.dto.UpdateTaskRequest;
import org.trello.my.trellomy.repository.TaskRepository;
import org.trello.my.trellomy.service.TaskService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    @Override
    public Task createTask(CreateTaskRequest request) {
        List<Task> tasks = taskRepository.findByListIdOrderByPositionAsc(request.getListId());

        int newPosition = tasks.isEmpty()
                ? 0
                : tasks.get(tasks.size() - 1).getPosition() + 1;

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .listId(request.getListId())
                .position(newPosition)
                .build();

        return taskRepository.save(task);
    }

    @Override
    @Transactional
    public Task updateTask(String taskId, UpdateTaskRequest request) {
        Task task = getTaskById(taskId);

        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }

        return task;
    }

    @Override
    public Task getTaskById(String taskId) {
        return taskRepository.findById(taskId).orElseThrow(() ->
                new NotFoundException("Task not found with id: " + taskId));
    }

    @Override
    @Transactional
    public Task moveTask(String taskId, MoveTaskRequest request) {
        Task task = getTaskById(taskId);

        String oldListId = task.getListId();
        String newListId = request.getTargetListId();
        int newPosition = request.getNewPosition();

        // 1. Переміщення в інший список
        if (!oldListId.equals(newListId)) {

            // Старий список
            List<Task> oldList = taskRepository.findByListIdOrderByPositionAsc(oldListId);
            oldList.removeIf(t -> t.getId().equals(taskId));
            reorderList(oldList);

            // Новий список
            List<Task> newList = taskRepository.findByListIdOrderByPositionAsc(newListId);
            insertIntoList(newList, task, newPosition);

            task.setListId(newListId); // оновлюємо listId

            return task;
        }

        // 2. Переміщення в межах одного списку
        List<Task> tasks = taskRepository.findByListIdOrderByPositionAsc(oldListId);
        tasks.removeIf(t -> t.getId().equals(taskId));
        insertIntoList(tasks, task, newPosition);

        return task;
    }

    @Override
    public List<Task> getTasksByList(String listId) {
        return taskRepository.findByListIdOrderByPositionAsc(listId);
    }

    @Override
    public void deleteTask(String taskId) {
        taskRepository.deleteById(taskId);
    }

    private void reorderList(List<Task> tasks) {
        for (int i = 0; i < tasks.size(); i++) {
            tasks.get(i).setPosition(i);
        }
    }

    private void insertIntoList(List<Task> tasks, Task task, int newPosition) {
        if (newPosition < 0) newPosition = 0;
        if (newPosition > tasks.size()) newPosition = tasks.size();

        tasks.add(newPosition, task);
        reorderList(tasks);
    }
}
