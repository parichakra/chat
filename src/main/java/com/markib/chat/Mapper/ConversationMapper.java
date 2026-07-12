package com.markib.chat.Mapper;

import com.markib.chat.Dto.ConversationDto;
import com.markib.chat.Model.Conversation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConversationMapper {


    private final UserMapper userMapper;



    public ConversationDto toDto(
            Conversation conversation
    ){

        return ConversationDto.builder()

                .id(conversation.getId())

                .userOne(
                        userMapper.toDto(
                                conversation.getUserOne()
                        )
                )

                .userTwo(
                        userMapper.toDto(
                                conversation.getUserTwo()
                        )
                )

                .build();

    }

}
