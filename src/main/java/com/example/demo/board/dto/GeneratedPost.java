package com.example.demo.board.dto;

import lombok.Data;

import java.util.List;

@Data
public class GeneratedPost {
    String title;
    String content;
    List<String> comments;
}
