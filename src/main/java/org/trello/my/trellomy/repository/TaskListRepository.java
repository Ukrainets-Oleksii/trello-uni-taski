package org.trello.my.trellomy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.trello.my.trellomy.model.TaskList;

import java.util.List;

public interface TaskListRepository extends JpaRepository<TaskList, String> {

    List<TaskList> findAllByBoardId(String boardId);
}