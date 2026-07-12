package com.markib.chat.Dto;

import lombok.*;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConversationDto {


    private Long id;


    private UserDto userOne;


    private UserDto userTwo;

}
