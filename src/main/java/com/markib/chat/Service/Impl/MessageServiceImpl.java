package com.markib.chat.Service.Impl;


import com.markib.chat.Exception.MessageNotFoundException;
import com.markib.chat.Model.Message;
import com.markib.chat.Repository.ConversationRepository;
import com.markib.chat.Repository.MessageRepository;
import com.markib.chat.Service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class MessageServiceImpl
        implements MessageService {


    private final MessageRepository messageRepository;


    private final ConversationRepository conversationRepository;


    @Override
    public Message sendMessage(
            Message message
    ) {


        return messageRepository.save(
                message
        );

    }


    @Override
    public List<Message> getMessages(
            Long conversationId
    ) {


        var conversation =
                conversationRepository.findById(
                                conversationId
                        )

                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Conversation not found"
                                )
                        );


        return messageRepository
                .findByConversationOrderByCreatedAtAsc(
                        conversation
                );

    }


    @Override
    public Message getMessage(Long id) {


        return messageRepository.findById(id)

                .orElseThrow(
                        () -> new MessageNotFoundException(id)
                );

    }


    @Override
    public void deleteMessage(Long id) {


        Message message =
                getMessage(id);


        message.setDeleted(true);


        messageRepository.save(
                message
        );

    }

}