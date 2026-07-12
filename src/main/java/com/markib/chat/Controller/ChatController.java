package com.markib.chat.Controller;

import com.markib.chat.Mapper.ConversationMapper;
import com.markib.chat.Mapper.MessageMapper;
import com.markib.chat.Mapper.UserMapper;
import com.markib.chat.Model.User;
import com.markib.chat.Service.ConversationService;
import com.markib.chat.Service.MessageService;
import com.markib.chat.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final UserService userService;
    private final ConversationService conversationService;
    private final MessageService messageService;
    private final MessageMapper messageMapper;
    private final UserMapper userMapper;
    private final ConversationMapper conversationMapper;

    @GetMapping
    public String chatLanding() {
        return "redirect:/users";
    }

    @GetMapping("/{conversationId}")
    public String chat(
            @PathVariable Long conversationId,
            @AuthenticationPrincipal UserDetails principal,
            Model model
    ) {
        User me = userService.findByUsername(principal.getUsername());
        var conversation = conversationService.getConversation(conversationId);

        // Only participants can view the conversation
        Long uid1 = conversation.getUserOne().getId();
        Long uid2 = conversation.getUserTwo().getId();
        if (!me.getId().equals(uid1) && !me.getId().equals(uid2)) {
            return "redirect:/conversations";
        }

        var messages = messageService.getMessages(conversationId)
                .stream()
                .map(messageMapper::toDto)
                .toList();

        var users = userService.getAllUsers()
                .stream()
                .map(userMapper::toDto)
                .toList();

        model.addAttribute("conversation", conversationMapper.toDto(conversation));
        model.addAttribute("messages", messages);
        model.addAttribute("users", users);
        model.addAttribute("me", userMapper.toDto(me));

        return "Chat/index";
    }
}
