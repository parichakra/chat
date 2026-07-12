package com.markib.chat.Dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageDto {

    private Long id;
    private Long conversationId;
    private UserDto sender;
    private String content;
    private String type;
    private String status;
    private boolean edited;
    private boolean deleted;

    // Full ISO-like pattern so JS can parse and format it
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
}
