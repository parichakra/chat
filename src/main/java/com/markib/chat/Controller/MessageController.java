package com.markib.chat.Controller;

import com.markib.chat.Service.MessageService;
import com.markib.chat.Model.Message;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    /** Soft-delete — only the sender can delete their own message */
    @PostMapping("/{id}/delete")
    public String deleteMessage(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails principal
    ) {
        Message message = messageService.getMessage(id);
        Long conversationId = message.getConversation().getId();
        if (message.getSender().getUsername().equals(principal.getUsername())) {
            messageService.deleteMessage(id);
        }
        return "redirect:/chat/" + conversationId;
    }
}
