package com.markib.chat.Controller;

import com.markib.chat.Dto.ChatMessagePayload;
import com.markib.chat.Dto.MessageDto;
import com.markib.chat.Mapper.MessageMapper;
import com.markib.chat.Model.*;
import com.markib.chat.Service.ConversationService;
import com.markib.chat.Service.MessageService;
import com.markib.chat.Service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Slf4j
@Controller
@RequiredArgsConstructor
public class WsChatController {

    private final MessageService messageService;
    private final ConversationService conversationService;
    private final UserService userService;
    private final MessageMapper messageMapper;
    private final SimpMessagingTemplate messagingTemplate;

    /**
     * Browser sends STOMP message to:  /app/chat.{conversationId}
     * Server broadcasts result to:     /topic/conversation.{conversationId}
     *
     * Principal is populated from the HTTP session at WebSocket handshake time.
     */
    @MessageMapping("/chat.{conversationId}")
    public void sendMessage(
            @DestinationVariable Long conversationId,
            ChatMessagePayload payload,
            Principal principal          // ← java.security.Principal, always works in @MessageMapping
    ) {
        if (principal == null) {
            log.warn("Unauthenticated WebSocket message ignored for conversation {}", conversationId);
            return;
        }
        if (payload == null || payload.getContent() == null || payload.getContent().isBlank()) {
            return;
        }

        try {
            Conversation conversation = conversationService.getConversation(conversationId);
            User sender = userService.findByUsername(principal.getName());

            Message saved = messageService.sendMessage(
                    Message.builder()
                            .conversation(conversation)
                            .sender(sender)
                            .content(payload.getContent().trim())
                            .type(MessageType.TEXT)
                            .status(MessageStatus.SENT)
                            .edited(false)
                            .deleted(false)
                            .build()
            );

            MessageDto dto = messageMapper.toDto(saved);

            log.debug("Broadcasting message {} to /topic/conversation.{}", dto.getId(), conversationId);

            messagingTemplate.convertAndSend(
                    "/topic/conversation." + conversationId,
                    dto
            );
        } catch (Exception e) {
            log.error("Error handling WebSocket message for conversation {}: {}", conversationId, e.getMessage(), e);
        }
    }
}
