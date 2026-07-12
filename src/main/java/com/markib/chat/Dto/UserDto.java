package com.markib.chat.Dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Long id;
    private String username;
    private String displayName;
    private String email;
    private String avatar;
    private String status;
    private String role;
}
