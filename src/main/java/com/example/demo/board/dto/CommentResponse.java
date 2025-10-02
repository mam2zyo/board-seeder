package com.example.demo.board.dto;

import com.example.demo.board.entity.Comment;
import lombok.Getter;

@Getter
public class CommentResponse {
    private final long id;
    private final String content;

    public CommentResponse(Comment entity) {
        this.id = entity.getId();
        this.content = entity.getContent();
    }
}
