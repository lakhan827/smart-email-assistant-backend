package com.email.writer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class EmailRequest {

    @NotBlank(message = "Email content cannot be empty")
    private String emailContent;

    @Pattern(
            regexp = "(?i)Professional|Friendly|Formal|Casual",
            message = "Tone must be Professional, Friendly, Formal or Casual"
    )
    @NotBlank(message = "Tone cannot be empty")
    private String tone;

    public String getEmailContent() {
        return emailContent;
    }

    public void setEmailContent(String emailContent) {
        this.emailContent = emailContent;
    }

    public String getTone() {
        return tone;
    }

    public void setTone(String tone) {
        this.tone = tone;
    }
}