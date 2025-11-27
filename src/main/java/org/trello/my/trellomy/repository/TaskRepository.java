package org.trello.my.trellomy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.trello.my.trellomy.model.Task;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, String> {

    List<Task> findByListIdOrderByPositionAsc(String listId);
}