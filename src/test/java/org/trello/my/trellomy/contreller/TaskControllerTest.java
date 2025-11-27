package org.trello.my.trellomy.contreller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.trello.my.trellomy.model.Task;
import org.trello.my.trellomy.model.dto.CreateTaskRequest;
import org.trello.my.trellomy.model.dto.MoveTaskRequest;
import org.trello.my.trellomy.model.dto.UpdateTaskRequest;
import org.trello.my.trellomy.service.TaskService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
@DisplayName("TaskController Tests")
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Autowired
    private ObjectMapper objectMapper;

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
    @DisplayName("Should create task via POST /tasks")
    void shouldCreateTask() throws Exception {
        // Given
        when(taskService.createTask(any(CreateTaskRequest.class))).thenReturn(testTask);

        // When/Then
        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("task-1"))
                .andExpect(jsonPath("$.title").value("Test Task"));

        verify(taskService).createTask(any(CreateTaskRequest.class));
    }

    @Test
    @DisplayName("Should update task via PUT /tasks/{id}")
    void shouldUpdateTask() throws Exception {
        // Given
        when(taskService.updateTask(anyString(), any(UpdateTaskRequest.class))).thenReturn(testTask);

        // When/Then
        mockMvc.perform(put("/tasks/task-1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("task-1"));

        verify(taskService).updateTask(anyString(), any(UpdateTaskRequest.class));
    }

    @Test
    @DisplayName("Should delete task via DELETE /tasks/{id}")
    void shouldDeleteTask() throws Exception {
        // When/Then
        mockMvc.perform(delete("/tasks/task-1"))
                .andExpect(status().isOk());

        verify(taskService).deleteTask("task-1");
    }

    @Test
    @DisplayName("Should move task via POST /tasks/{id}/move")
    void shouldMoveTask() throws Exception {
        // Given
        when(taskService.moveTask(anyString(), any(MoveTaskRequest.class))).thenReturn(testTask);

        // When/Then
        mockMvc.perform(post("/tasks/task-1/move")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(moveRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("task-1"));

        verify(taskService).moveTask(anyString(), any(MoveTaskRequest.class));
    }

    @Test
    @DisplayName("Should get tasks by list via GET /tasks/list/{listId}")
    void shouldGetTasksByList() throws Exception {
        // Given
        List<Task> tasks = List.of(testTask);
        when(taskService.getTasksByList("list-1")).thenReturn(tasks);

        // When/Then
        mockMvc.perform(get("/tasks/list/list-1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("task-1"))
                .andExpect(jsonPath("$[0].title").value("Test Task"));

        verify(taskService).getTasksByList("list-1");
    }
}

