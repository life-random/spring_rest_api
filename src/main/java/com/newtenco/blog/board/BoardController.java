package com.newtenco.blog.board;

import com.newtenco.blog.core.util.ErrorCode;
import com.newtenco.blog.core.util.Resp;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class BoardController {

    private final BoardService boardService;

    @GetMapping("/api/boards")
    public ResponseEntity<?> list() {
        return Resp.fail(ErrorCode.BOARD_NOT_FOUND, List.of());
        //return Resp.ok(boardService.글목록());
    }
}