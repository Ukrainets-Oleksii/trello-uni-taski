package org.trello.my.trellomy.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.trello.my.trellomy.model.Task;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@DisplayName("TaskRepository Tests")
class TaskRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private TaskRepository taskRepository;

    private Task testTask;

    @BeforeEach
    void setUp() {
        testTask = Task.builder()
                .title("Test Task")
                .description("Test Description")
                .listId("list-1")
                .position(0)
                .build();
    }

    @Test
    @DisplayName("Should save task successfully")
    void shouldSaveTaskSuccessfully() {
        // When
        Task saved = taskRepository.save(testTask);
        entityManager.flush();
        entityManager.clear();

        // Then
        assertThat(saved.getId()).isNotNull();
        Task found = entityManager.find(Task.class, saved.getId());
        assertThat(found).isNotNull();
        assertThat(found.getTitle()).isEqualTo("Test Task");
    }

    @Test
    @DisplayName("Should find tasks by list id ordered by position")
    void shouldFindTasksByListIdOrderedByPosition() {
        // Given
        Task task1 = Task.builder()
                .title("Task 1")
                .listId("list-1")
                .position(0)
                .build();
        Task task2 = Task.builder()
                .title("Task 2")
                .listId("list-1")
                .position(1)
                .build();
        Task task3 = Task.builder()
                .title("Task 3")
                .listId("list-2")
                .position(0)
                .build();

        entityManager.persist(task1);
        entityManager.persist(task2);
        entityManager.persist(task3);
        entityManager.flush();
        entityManager.clear();

        // When
        List<Task> tasks = taskRepository.findByListIdOrderByPositionAsc("list-1");

        // Then
        assertThat(tasks).hasSize(2);
        assertThat(tasks.get(0).getPosition()).isEqualTo(0);
        assertThat(tasks.get(1).getPosition()).isEqualTo(1);
        assertThat(tasks.get(0).getTitle()).isEqualTo("Task 1");
        assertThat(tasks.get(1).getTitle()).isEqualTo("Task 2");
    }

    @Test
    @DisplayName("Should delete task by id")
    void shouldDeleteTaskById() {
        // Given
        Task saved = entityManager.persistAndFlush(testTask);
        String taskId = saved.getId();

        // When
        taskRepository.deleteById(taskId);
        entityManager.flush();
        entityManager.clear();

        // Then
        Task found = entityManager.find(Task.class, taskId);
        assertThat(found).isNull();
    }
}

