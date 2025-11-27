package org.trello.my.trellomy.service;

import org.trello.my.trellomy.model.TaskList;

import java.util.List;

public interface TaskListService {

    TaskList createList(String name, String boardId);

    List<TaskList> getLists(String boardId);
}