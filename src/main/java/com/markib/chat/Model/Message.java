package com.markib.chat.Model;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Message extends BaseEntity {


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="conversation_id")
    private Conversation conversation;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="sender_id")
    private User sender;



    @Column(columnDefinition = "TEXT")
    private String content;



    @Enumerated(EnumType.STRING)
    private MessageType type;



    @Enumerated(EnumType.STRING)
    private MessageStatus status;



    private boolean edited;


    private boolean deleted;

}