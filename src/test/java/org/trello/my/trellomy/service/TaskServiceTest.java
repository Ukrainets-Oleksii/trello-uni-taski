package org.trello.my.trellomy.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.trello.my.trellomy.exception.NotFoundException;
import org.trello.my.trellomy.model.Task;
import org.trello.my.trellomy.model.dto.CreateTaskRequest;
import org.trello.my.trellomy.model.dto.MoveTaskRequest;
import org.trello.my.trellomy.model.dto.UpdateTaskRequest;
import org.trello.my.trellomy.repository.TaskRepository;
import org.trello.my.trellomy.service.impl.TaskServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("TaskService Tests")
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    private Task testTask;
    private CreateTaskRequest createRequest;
    private UpdateTaskRequest updateRequest;
    private MoveTaskRequest moveRequest;

    @BeforeEach
    void setUp() {
        testTask = Task.builder()
                .id("task-1")
                .title("Test Task")
                .description("Test Description")
                .listId("list-1")
                .position(0)
                .build();

        createRequest = new CreateTaskRequest();
        createRequest.setTitle("New Task");
        createRequest.setDescription("New Description");
        createRequest.setListId("list-1");

        updateRequest = new UpdateTaskRequest();
        updateRequest.setTitle("Updated Task");
        updateRequest.setDescription("Updated Description");

        moveRequest = new MoveTaskRequest();
        moveRequest.setTargetListId("list-2");
        moveRequest.setNewPosition(1);
    }

    @Test
    @DisplayName("Should create task with correct position")
    void shouldCreateTaskWithCorrectPosition() {
        // Given
        List<Task> existingTasks = new ArrayList<>();
        when(taskRepository.findByListIdOrderByPositionAsc("list-1")).thenReturn(existingTasks);
        when(taskRepository.save(any(Task.class))).thenReturn(testTask);

        // When
        Task result = taskService.createTask(createRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Test Task");
        verify(taskRepository).findByListIdOrderByPositionAsc("list-1");
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    @DisplayName("Should create task with incremented position when list has tasks")
    void shouldCreateTaskWithIncrementedPosition() {
        // Given
        Task existingTask = Task.builder()
                .id("task-0")
                .title("Existing Task")
                .listId("list-1")
                .position(0)
                .build();
        List<Task> existingTasks = List.of(existingTask);
        when(taskRepository.findByListIdOrderByPositionAsc("list-1")).thenReturn(existingTasks);
        when(taskRepository.save(any(Task.class))).thenReturn(testTask);

        // When
        Task result = taskService.createTask(createRequest);

        // Then
        assertThat(result).isNotNull();
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    @DisplayName("Should update task successfully")
    void shouldUpdateTaskSuccessfully() {
        // Given
        when(taskRepository.findById("task-1")).thenReturn(Optional.of(testTask));

        // When
        Task result = taskService.updateTask("task-1", updateRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Updated Task");
        assertThat(result.getDescription()).isEqualTo("Updated Description");
        verify(taskRepository).findById("task-1");
    }

    @Test
    @DisplayName("Should throw NotFoundException when updating non-existent task")
    void shouldThrowNotFoundExceptionWhenUpdatingNonExistentTask() {
        // Given
        when(taskRepository.findById("non-existent")).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> taskService.updateTask("non-existent", updateRequest))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Task not found");
    }

    @Test
    @DisplayName("Should get task by id successfully")
    void shouldGetTaskByIdSuccessfully() {
        // Given
        when(taskRepository.findById("task-1")).thenReturn(Optional.of(testTask));

        // When
        Task result = taskService.getTaskById("task-1");

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo("task-1");
        verify(taskRepository).findById("task-1");
    }

    @Test
    @DisplayName("Should throw NotFoundException when task not found")
    void shouldThrowNotFoundExceptionWhenTaskNotFound() {
        // Given
        when(taskRepository.findById("non-existent")).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> taskService.getTaskById("non-existent"))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining("Task not found");
    }

    @Test
    @DisplayName("Should move task to different list")
    void shouldMoveTaskToDifferentList() {
        // Given
        Task taskToMove = Task.builder()
                .id("task-1")
                .title("Task to Move")
                .listId("list-1")
                .position(0)
                .build();

        List<Task> oldList = new ArrayList<>();
        List<Task> newList = new ArrayList<>();

        when(taskRepository.findById("task-1")).thenReturn(Optional.of(taskToMove));
        when(taskRepository.findByListIdOrderByPositionAsc("list-1")).thenReturn(oldList);
        when(taskRepository.findByListIdOrderByPositionAsc("list-2")).thenReturn(newList);
        when(taskRepository.save(any(Task.class))).thenReturn(taskToMove);

        // When
        Task result = taskService.moveTask("task-1", moveRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getListId()).isEqualTo("list-2");
        verify(taskRepository).findById("task-1");
    }

    @Test
    @DisplayName("Should get tasks by list id")
    void shouldGetTasksByListId() {
        // Given
        List<Task> tasks = List.of(testTask);
        when(taskRepository.findByListIdOrderByPositionAsc("list-1")).thenReturn(tasks);

        // When
        List<Task> result = taskService.getTasksByList("list-1");

        // Then
        assertThat(result).isNotNull();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo("task-1");
        verify(taskRepository).findByListIdOrderByPositionAsc("list-1");
    }

    @Test
    @DisplayName("Should delete task successfully")
    void shouldDeleteTaskSuccessfully() {
        // When
        taskService.deleteTask("task-1");

        // Then
        verify(taskRepository).deleteById("task-1");
    }
}

