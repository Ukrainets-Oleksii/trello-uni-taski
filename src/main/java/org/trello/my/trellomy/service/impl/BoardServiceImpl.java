package org.trello.my.trellomy.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.trello.my.trellomy.model.Board;
import org.trello.my.trellomy.repository.BoardRepository;
import org.trello.my.trellomy.service.BoardService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
    private final BoardRepository boardRepository;

    @Override
    public Board createBoard(String name) {
        return boardRepository.save(
                Board.builder()
                        .name(name)
                        .build()
        );
    }

    @Override
    public List<Board> getBoards() {
        return boardRepository.findAll();
    }
}
