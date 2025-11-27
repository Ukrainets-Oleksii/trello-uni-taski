package org.trello.my.trellomy.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.trello.my.trellomy.model.Board;
import org.trello.my.trellomy.repository.BoardRepository;
import org.trello.my.trellomy.service.impl.BoardServiceImpl;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("BoardService Tests")
class BoardServiceTest {

    @Mock
    private BoardRepository boardRepository;

    @InjectMocks
    private BoardServiceImpl boardService;

    private Board testBoard;

    @BeforeEach
    void setUp() {
        testBoard = Board.builder()
                .id("board-1")
                .name("Test Board")
                .build();
    }

    @Test
    @DisplayName("Should create board successfully")
    void shouldCreateBoardSuccessfully() {
        // Given
        when(boardRepository.save(any(Board.class))).thenReturn(testBoard);

        // When
        Board result = boardService.createBoard("Test Board");

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Test Board");
        verify(boardRepository).save(any(Board.class));
    }

    @Test
    @DisplayName("Should get all boards")
    void shouldGetAllBoards() {
        // Given
        List<Board> boards = List.of(testBoard);
        when(boardRepository.findAll()).thenReturn(boards);

        // When
        List<Board> result = boardService.getBoards();

        // Then
        assertThat(result).isNotNull();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Test Board");
        verify(boardRepository).findAll();
    }
}

