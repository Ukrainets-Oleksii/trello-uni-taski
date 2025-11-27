package org.trello.my.trellomy.contreller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.trello.my.trellomy.model.Board;
import org.trello.my.trellomy.service.BoardService;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BoardController.class)
@DisplayName("BoardController Tests")
class BoardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BoardService boardService;

    private Board testBoard;

    @BeforeEach
    void setUp() {
        testBoard = Board.builder()
                .id("board-1")
                .name("Test Board")
                .build();
    }

    @Test
    @DisplayName("Should create board via POST /boards")
    void shouldCreateBoard() throws Exception {
        // Given
        when(boardService.createBoard(anyString())).thenReturn(testBoard);

        // When/Then
        mockMvc.perform(post("/boards")
                        .param("name", "Test Board"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("board-1"))
                .andExpect(jsonPath("$.name").value("Test Board"));

        verify(boardService).createBoard("Test Board");
    }

    @Test
    @DisplayName("Should get all boards via GET /boards")
    void shouldGetAllBoards() throws Exception {
        // Given
        List<Board> boards = List.of(testBoard);
        when(boardService.getBoards()).thenReturn(boards);

        // When/Then
        mockMvc.perform(get("/boards"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("board-1"))
                .andExpect(jsonPath("$[0].name").value("Test Board"));

        verify(boardService).getBoards();
    }
}

