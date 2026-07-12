package com.markib.chat.Controller;

import com.markib.chat.Dto.ConversationDto;
import com.markib.chat.Mapper.ConversationMapper;
import com.markib.chat.Model.User;
import com.markib.chat.Service.ConversationService;
import com.markib.chat.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/conversations")
@RequiredArgsConstructor
public class ConversationController {

    private final ConversationService conversationService;
    private final ConversationMapper conversationMapper;
    private final UserService userService;

    /** List all conversations (admin sees all; user sees their own) */
    @GetMapping
    public String conversations(
            @AuthenticationPrincipal UserDetails principal,
            Model model
    ) {
        List<ConversationDto> conversations = conversationService
                .getAllConversations()
                .stream()
                .map(conversationMapper::toDto)
                .toList();

        model.addAttribute("conversations", conversations);
        return "conversation/list";
    }

    /**
     * Create or find a conversation between the logged-in user and another user,
     * then redirect to the chat view.
     */
    @GetMapping("/start")
    public String startConversation(
            @RequestParam Long userTwoId,
            @AuthenticationPrincipal UserDetails principal
    ) {
        User me = userService.findByUsername(principal.getUsername());
        var conversation = conversationService.createConversation(me.getId(), userTwoId);
        return "redirect:/chat/" + conversation.getId();
    }

    @GetMapping("/{id}")
    public String openConversation(@PathVariable Long id) {
        return "redirect:/chat/" + id;
    }
}
