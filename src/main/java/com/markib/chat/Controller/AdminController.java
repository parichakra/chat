package com.markib.chat.Controller;

import com.markib.chat.Dto.UserDto;
import com.markib.chat.Mapper.UserMapper;
import com.markib.chat.Model.Role;
import com.markib.chat.Model.User;
import com.markib.chat.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final UserMapper userMapper;

    /** Admin dashboard — list all users */
    @GetMapping
    public String dashboard(Model model) {
        List<UserDto> users = userService.getAllUsers()
                .stream()
                .map(userMapper::toDto)
                .toList();
        model.addAttribute("users", users);
        return "admin/dashboard";
    }

    /** Show create-user form */
    @GetMapping("/users/new")
    public String newUserForm(Model model) {
        model.addAttribute("roles", Role.values());
        return "admin/user-form";
    }

    /** Create a new user */
    @PostMapping("/users")
    public String createUser(
            @RequestParam String username,
            @RequestParam String displayName,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam(defaultValue = "USER") Role role,
            RedirectAttributes ra
    ) {
        try {
            User user = User.builder()
                    .username(username)
                    .displayName(displayName)
                    .email(email)
                    .password(password)   // will be encoded in service
                    .role(role)
                    .build();
            userService.createUser(user);
            ra.addFlashAttribute("success", "User '" + username + "' created successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Could not create user: " + e.getMessage());
        }
        return "redirect:/admin";
    }

    /** Delete a user */
    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id, RedirectAttributes ra) {
        userService.deleteUser(id);
        ra.addFlashAttribute("success", "User deleted.");
        return "redirect:/admin";
    }
}
