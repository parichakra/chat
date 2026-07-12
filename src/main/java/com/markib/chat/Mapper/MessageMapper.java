package com.markib.chat.Mapper;


import com.markib.chat.Dto.MessageDto;
import com.markib.chat.Model.Message;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;



@Component
@RequiredArgsConstructor
public class MessageMapper {


    private final UserMapper userMapper;



    public MessageDto toDto(Message message){


        return MessageDto.builder()

                .id(message.getId())


                .conversationId(
                        message.getConversation()
                                .getId()
                )


                .sender(
                        userMapper.toDto(
                                message.getSender()
                        )
                )


                .content(
                        message.getContent()
                )


                .type(
                        message.getType()
                                .name()
                )


                .status(
                        message.getStatus()
                                .name()
                )


                .edited(
                        message.isEdited()
                )


                .deleted(
                        message.isDeleted()
                )


                .createdAt(
                        message.getCreatedAt()
                )


                .build();

    }

}