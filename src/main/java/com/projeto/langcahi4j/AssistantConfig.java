package com.projeto.langcahi4j;

import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AssistantConfig {
    @Value("${gemini.api-key}")
    private String groqApiKey;

    @Value("${gemini.model}")
    private String gorqModel;

    @Bean
    public GoogleAiGeminiChatModel openAiChatModel() {
        return GoogleAiGeminiChatModel.builder()
                .apiKey(groqApiKey)
                .modelName(gorqModel)
                .build();
    }

    @Bean
    public AssistantAiService assistant(GoogleAiGeminiChatModel model, AssistantTools assistantTools) {
        return AiServices.builder(AssistantAiService.class)
                .chatModel(model)
                .tools(assistantTools) // registra a ferramenta no Serviço IA
                .build();
    }
}
