package com.markib.chat.Config;

import com.markib.chat.Model.Role;
import com.markib.chat.Model.User;
import com.markib.chat.Model.UserStatus;
import com.markib.chat.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {

            // ── Admin account ──────────────────────────────────────────
            userRepository.save(User.builder()
                    .username("admin")
                    .displayName("Administrator")
                    .email("admin@chatapp.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .avatar("https://ui-avatars.com/api/?name=Admin&background=dc2626&color=fff")
                    .status(UserStatus.ONLINE)
                    .build());

            // ── Demo chat users ────────────────────────────────────────
            userRepository.save(User.builder()
                    .username("alice")
                    .displayName("Alice Johnson")
                    .email("alice@example.com")
                    .password(passwordEncoder.encode("alice123"))
                    .role(Role.USER)
                    .avatar("https://ui-avatars.com/api/?name=Alice+Johnson&background=4f46e5&color=fff")
                    .status(UserStatus.ONLINE)
                    .build());

            userRepository.save(User.builder()
                    .username("bob")
                    .displayName("Bob Smith")
                    .email("bob@example.com")
                    .password(passwordEncoder.encode("bob123"))
                    .role(Role.USER)
                    .avatar("https://ui-avatars.com/api/?name=Bob+Smith&background=0891b2&color=fff")
                    .status(UserStatus.ONLINE)
                    .build());

            userRepository.save(User.builder()
                    .username("carol")
                    .displayName("Carol White")
                    .email("carol@example.com")
                    .password(passwordEncoder.encode("carol123"))
                    .role(Role.USER)
                    .avatar("https://ui-avatars.com/api/?name=Carol+White&background=059669&color=fff")
                    .status(UserStatus.AWAY)
                    .build());

            log.info("Seeded admin (admin/admin123) and demo users (alice/alice123, bob/bob123, carol/carol123).");
        }
    }
}
