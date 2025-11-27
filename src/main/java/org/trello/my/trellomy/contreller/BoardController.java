package org.trello.my.trellomy.contreller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.trello.my.trellomy.model.Board;
import org.trello.my.trellomy.service.BoardService;

import java.util.List;

@RestController
@RequestMapping("/boards")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @PostMapping
    public Board createBoard(@RequestParam String name) {
        return boardService.createBoard(name);
    }

    @GetMapping
    public List<Board> getBoards() {
        return boardService.getBoards();
    }
}