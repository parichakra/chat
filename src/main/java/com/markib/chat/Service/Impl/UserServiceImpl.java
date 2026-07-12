package com.markib.chat.Service.Impl;

import com.markib.chat.Exception.UserNotFoundException;
import com.markib.chat.Model.Role;
import com.markib.chat.Model.User;
import com.markib.chat.Model.UserStatus;
import com.markib.chat.Repository.UserRepository;
import com.markib.chat.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User createUser(User user) {
        // Hash the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Default role to USER if not set
        if (user.getRole() == null) {
            user.setRole(Role.USER);
        }
        // Default status
        if (user.getStatus() == null) {
            user.setStatus(UserStatus.OFFLINE);
        }
        // Auto-generate avatar if blank
        if (user.getAvatar() == null || user.getAvatar().isBlank()) {
            String name = user.getDisplayName() != null ? user.getDisplayName() : user.getUsername();
            user.setAvatar("https://ui-avatars.com/api/?name=" + name.replace(" ", "+")
                    + "&background=4f46e5&color=fff");
        }
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(Long id, User user) {
        User existing = getUserById(id);
        if (user.getDisplayName() != null) existing.setDisplayName(user.getDisplayName());
        if (user.getAvatar() != null && !user.getAvatar().isBlank()) existing.setAvatar(user.getAvatar());
        if (user.getEmail() != null) existing.setEmail(user.getEmail());
        return userRepository.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(-1L));
    }
}
