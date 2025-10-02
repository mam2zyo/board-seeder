package com.example.demo.board.dto;

import com.example.demo.board.entity.Post;
import lombok.Getter;

import java.util.List;

@Getter
public class PostResponse {

    private final long id;
    private final String title;
    private final String content;
    private final List<CommentResponse> comments;

    public PostResponse(Post entity) {
        this.id = entity.getId();
        this.title = entity.getTitle();
        this.content = entity.getContent();
        this.comments = entity.getComments().stream()
                .map(CommentResponse::new)
                .toList();
    }
}
