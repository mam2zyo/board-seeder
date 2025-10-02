package com.example.demo.board.service;

import com.example.demo.board.dto.GeneratedBoardPayload;
import com.example.demo.board.dto.GeneratedPost;
import com.example.demo.board.dto.PostResponse;
import com.example.demo.board.entity.Comment;
import com.example.demo.board.entity.Post;
import com.example.demo.board.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardSeederService boardSeederService;
    private final PostRepository postRepository;

    @Transactional
    public int processSeeding(String topic, int postCount, int minComments, int maxComments) {

        GeneratedBoardPayload payload = boardSeederService.generate(topic, postCount, minComments, maxComments);

        List<Post> postsToSave = payload.getPosts().stream()
                .map(this::convertDtoToEntity)
                .collect(Collectors.toList());

        postRepository.saveAll(postsToSave);

        return postsToSave.size();
    }

    @Transactional(readOnly = true)
    public List<PostResponse> getAllPosts() {
        return postRepository.findAll().stream()
                .map(PostResponse::new)
                .toList();
    }

    private Post convertDtoToEntity(GeneratedPost dto) {
        Post post = new Post(dto.getTitle(), dto.getContent());
        dto.getComments().forEach(commentContent -> {
            Comment comment = new Comment(commentContent);
            post.addComment(comment);
        });
        return post;
    }
}
