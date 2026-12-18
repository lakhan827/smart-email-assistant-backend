
package com.email.writer.service;

import com.email.writer.dto.EmailRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class EmailGeneratorService {

    private final ChatClient chatClient;

    public EmailGeneratorService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String generateEmailReply(EmailRequest request) {

        String prompt = """
                Write one clear, concise and natural email reply.

                Follow these rules:
                1. Use the requested tone.
                2. Return only one email with subject, greeting, body and closing.
                3. Never invent dates, times, availability, names, phone numbers or facts.
                4. If information is missing, use a suitable placeholder.
                5. Keep the reply relevant to the original email.
                6. Do not provide explanations or multiple options.
                7. Never promise a deadline or completion time unless explicitly provided.
                8. Never claim that a file, resume or document is attached unless confirmed.
                9. Never invent actions, availability or commitments on behalf of the user.

                Original Email:
                %s

                Requested Tone:
                %s
                """.formatted(request.getEmailContent(), request.getTone());

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
