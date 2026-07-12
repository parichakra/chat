package com.markib.chat.Controller;

import com.markib.chat.Dto.UserDto;
import com.markib.chat.Mapper.UserMapper;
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
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;
    private final ConversationService conversationService;

    /** List all users — excludes the currently logged-in user */
    @GetMapping
    public String users(
            @AuthenticationPrincipal UserDetails principal,
            Model model
    ) {
        User me = userService.findByUsername(principal.getUsername());

        List<UserDto> users = userService.getAllUsers()
                .stream()
                .filter(u -> !u.getId().equals(me.getId()))
                .map(userMapper::toDto)
                .toList();

        model.addAttribute("users", users);
        model.addAttribute("me", userMapper.toDto(me));
        return "users/list";
    }

    /** Profile page */
    @GetMapping("/{id}")
    public String profile(@PathVariable Long id, Model model) {
        model.addAttribute("user", userMapper.toDto(userService.getUserById(id)));
        return "users/profile";
    }

    /**
     * Start a chat with a specific user.
     * The logged-in user is userOne; the target is userTwo.
     */
    @GetMapping("/{id}/chat")
    public String chatWith(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails principal
    ) {
        User me = userService.findByUsername(principal.getUsername());
        var conversation = conversationService.createConversation(me.getId(), id);
        return "redirect:/chat/" + conversation.getId();
    }
}
