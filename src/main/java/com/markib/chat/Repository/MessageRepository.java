package com.markib.chat.Repository;

import com.markib.chat.Model.Conversation;
import com.markib.chat.Model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface MessageRepository
        extends JpaRepository<Message,Long> {


    List<Message> findByConversationOrderByCreatedAtAsc(
            Conversation conversation
    );

}
