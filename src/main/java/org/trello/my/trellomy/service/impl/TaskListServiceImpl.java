package org.trello.my.trellomy.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.trello.my.trellomy.model.Task;
import org.trello.my.trellomy.model.TaskList;
import org.trello.my.trellomy.repository.TaskListRepository;
import org.trello.my.trellomy.service.TaskListService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskListServiceImpl implements TaskListService {
    private final TaskListRepository taskListRepository;

    @Override
    public TaskList createList(String name, String boardId) {
        return taskListRepository.save(
                TaskList.builder()
                        .name(name)
                        .boardId(boardId)
                        .build()
        );
    }

    @Override
    public List<TaskList> getLists(String boardId) {
        return taskListRepository.findAllByBoardId(boardId);
    }
}
