package com.codingshuttle.projects.lovable.clone.entity;
import com.codingshuttle.projects.lovable.clone.enums.MessageRole;

import java.time.Instant;
public class ChatMessage {
    Long id;
    ChatSession chatSession;
    String content;
    MessageRole role;
    String toolCalls;
    Integer tokensUsed;
    Instant createdAt;

}
