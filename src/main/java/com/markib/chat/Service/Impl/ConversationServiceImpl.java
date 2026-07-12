package com.markib.chat.Service.Impl;





import com.markib.chat.Exception.ConversationNotFoundException;
import com.markib.chat.Exception.UserNotFoundException;
import com.markib.chat.Model.Conversation;
import com.markib.chat.Model.User;
import com.markib.chat.Repository.ConversationRepository;
import com.markib.chat.Repository.UserRepository;
import com.markib.chat.Service.ConversationService;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


import java.util.List;



@Service
@RequiredArgsConstructor
public class ConversationServiceImpl
        implements ConversationService {


    private final ConversationRepository conversationRepository;

    private final UserRepository userRepository;



    @Override
    public Conversation createConversation(
            Long userOneId,
            Long userTwoId
    ){


        User userOne =
                userRepository.findById(userOneId)

                        .orElseThrow(
                                () -> new UserNotFoundException(userOneId)
                        );


        User userTwo =
                userRepository.findById(userTwoId)

                        .orElseThrow(
                                () -> new UserNotFoundException(userTwoId)
                        );



        return conversationRepository
                .findByUserOneAndUserTwo(userOne,userTwo)

                .or(() ->
                        conversationRepository
                                .findByUserTwoAndUserOne(userOne,userTwo)
                )

                .orElseGet(() -> {

                    Conversation conversation =
                            Conversation.builder()
                                    .userOne(userOne)
                                    .userTwo(userTwo)
                                    .build();


                    return conversationRepository.save(conversation);

                });


    }



    @Override
    public Conversation getConversation(Long id){


        return conversationRepository.findById(id)

                .orElseThrow(
                        () -> new ConversationNotFoundException(id)
                );

    }



    @Override
    public List<Conversation> getAllConversations(){

        return conversationRepository.findAll();

    }


}