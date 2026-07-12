package com.markib.chat.Exception;

public class MessageNotFoundException extends RuntimeException {


    public MessageNotFoundException(Long id) {
        super("Message not found with id : " + id);
    }
}