package org.trello.my.trellomy.service;

import org.trello.my.trellomy.model.Board;

import java.util.List;

public interface BoardService {

    Board createBoard(String name);

    List<Board> getBoards();
}