package com.projeto.langcahi4j;

import dev.langchain4j.service.Result;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/assistant")
public class AssistantController {

    private final AssistantAiService assistantAIService;


    public AssistantController(@Qualifier("assistantAiService") AssistantAiService assistantAIService) {
        this.assistantAIService = assistantAIService;
    }

    @PostMapping
    public String askAssistant(@RequestBody String userMessage) {
        Result<String> result = assistantAIService.handleRequest(userMessage);
        return result.content();
    }
}
