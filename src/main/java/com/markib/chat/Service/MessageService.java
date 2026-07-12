package com.markib.chat.Service;

import com.markib.chat.Model.Message;

import java.util.List;

import java.util.List;


public interface MessageService {


    Message sendMessage(Message message);


    List<Message> getMessages(Long conversationId);


    Message getMessage(Long id);


    void deleteMessage(Long id);

}
