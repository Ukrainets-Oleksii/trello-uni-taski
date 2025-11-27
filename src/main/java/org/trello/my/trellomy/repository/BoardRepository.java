package org.trello.my.trellomy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.trello.my.trellomy.model.Board;

public interface BoardRepository extends JpaRepository<Board, String> {
}