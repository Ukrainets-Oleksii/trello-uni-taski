package org.trello.my.trellomy.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.trello.my.trellomy.model.TaskList;
import org.trello.my.trellomy.repository.TaskListRepository;
import org.trello.my.trellomy.service.impl.TaskListServiceImpl;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("TaskListService Tests")
class TaskListServiceTest {

    @Mock
    private TaskListRepository taskListRepository;

    @InjectMocks
    private TaskListServiceImpl taskListService;

    private TaskList testTaskList;

    @BeforeEach
    void setUp() {
        testTaskList = TaskList.builder()
                .id("list-1")
                .name("Test List")
                .boardId("board-1")
                .build();
    }

    @Test
    @DisplayName("Should create task list successfully")
    void shouldCreateTaskListSuccessfully() {
        // Given
        when(taskListRepository.save(any(TaskList.class))).thenReturn(testTaskList);

        // When
        TaskList result = taskListService.createList("Test List", "board-1");

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Test List");
        assertThat(result.getBoardId()).isEqualTo("board-1");
        verify(taskListRepository).save(any(TaskList.class));
    }

    @Test
    @DisplayName("Should get lists by board id")
    void shouldGetListsByBoardId() {
        // Given
        List<TaskList> lists = List.of(testTaskList);
        when(taskListRepository.findAllByBoardId("board-1")).thenReturn(lists);

        // When
        List<TaskList> result = taskListService.getLists("board-1");

        // Then
        assertThat(result).isNotNull();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Test List");
        verify(taskListRepository).findAllByBoardId("board-1");
    }
}

