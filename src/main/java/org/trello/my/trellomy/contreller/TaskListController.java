package org.trello.my.trellomy.contreller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.trello.my.trellomy.model.TaskList;
import org.trello.my.trellomy.service.TaskListService;

import java.util.List;

@RestController
@RequestMapping("/lists")
@RequiredArgsConstructor
public class TaskListController {

    private final TaskListService taskListService;

    @PostMapping
    public TaskList createList(@RequestParam String name,
                               @RequestParam String boardId) {
        return taskListService.createList(name, boardId);
    }

    @GetMapping("/board/{boardId}")
    public List<TaskList> getLists(@PathVariable String boardId) {
        return taskListService.getLists(boardId);
    }
}