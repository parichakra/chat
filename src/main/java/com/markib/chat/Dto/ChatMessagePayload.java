package com.markib.chat.Dto;

import lombok.*;

/**
 * Payload sent by the browser over STOMP to /app/chat.{conversationId}.
 * Only the content is needed — sender is resolved from the Security principal.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessagePayload {
    private String content;
}
