package com.example.demo.board.controller;

import com.example.demo.board.dto.PostResponse;
import com.example.demo.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @PostMapping("/seed")
    public ResponseEntity<String> seedBoardData(
            @RequestParam(defaultValue = "스프링 부트") String topic,
            @RequestParam(defaultValue = "5") int postCount,
            @RequestParam(defaultValue = "2") int minComments,
            @RequestParam(defaultValue = "5") int maxComments) {

        int size = boardService.processSeeding(topic, postCount, minComments, maxComments);

        return ResponseEntity.ok(String.valueOf(size) + "개의 게시글과 관련 댓글이 성공적으로 생성 및 저장되었습니다.");
    }

    @GetMapping
    public ResponseEntity<List<PostResponse>> getPosts() {

        List<PostResponse> posts = boardService.getAllPosts();
        return ResponseEntity.ok(posts);
    }
}
