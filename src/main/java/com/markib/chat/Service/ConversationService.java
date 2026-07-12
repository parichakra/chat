package com.markib.chat.Service;

import com.markib.chat.Model.Conversation;

import java.util.List;


public interface ConversationService {


    Conversation createConversation(
            Long userOneId,
            Long userTwoId
    );


    Conversation getConversation(Long id);


    List<Conversation> getAllConversations();

}