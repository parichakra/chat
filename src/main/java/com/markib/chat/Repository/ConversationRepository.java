package com.markib.chat.Repository;

import com.markib.chat.Model.Conversation;
import com.markib.chat.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface ConversationRepository
        extends JpaRepository<Conversation, Long> {


    Optional<Conversation>
    findByUserOneAndUserTwo(
            User userOne,
            User userTwo
    );


    Optional<Conversation>
    findByUserTwoAndUserOne(
            User userTwo,
            User userOne
    );

}