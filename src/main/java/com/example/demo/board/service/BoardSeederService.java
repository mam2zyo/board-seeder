package com.example.demo.board.service;

import com.example.demo.board.dto.GeneratedBoardPayload;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class BoardSeederService {

    private final ChatClient chatClient;

    public BoardSeederService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public GeneratedBoardPayload generate(String topic, int postCount, int minComments, int maxComments) {
        // 1. BeanOutputConverter 생성
        var outputConverter = new BeanOutputConverter<>(GeneratedBoardPayload.class);

        // 2. 프롬프트 템플릿 작성 (가장 중요한 부분!)
        String userPrompt = """
            주제: "{topic}"
            
            위 주제와 관련된 블로그 게시글을 {postCount}개 생성해줘.
            
            요구사항:
            - 각 게시글은 제목(title), 본문(content), 그리고 댓글(comments) 목록을 포함해야 해.
            - 제목은 20자에서 60자 사이의 한글로 작성해줘.
            - 본문은 150자에서 300자 사이의 자연스러운 한글로 작성하고, 마크다운 형식은 사용하지 마.
            - 각 게시글마다 {minComments}개에서 {maxComments}개 사이의 댓글을 생성해줘.
            - 댓글은 한 문장으로, 게시글에 대한 간단한 반응이나 의견을 나타내야 해.
            - 민감하거나 폭력적인 내용, 욕설, 실제 인물의 이름은 절대 포함하지 마.
            
            반드시 다음 JSON 형식에 맞춰서 응답을 생성해야 해:
            {format}
            """;

        // 3. Prompt 객체 생성
        PromptTemplate promptTemplate = new PromptTemplate(userPrompt);
        Prompt prompt = promptTemplate.create(Map.of(
                "topic", topic,
                "postCount", postCount,
                "minComments", minComments,
                "maxComments", maxComments,
                "format", outputConverter.getFormat() // JSON 스키마 주입
        ));

        // 4. 파싱된 DTO 반환
        return chatClient.prompt(prompt)
                .call()
                .entity(outputConverter);
    }
}