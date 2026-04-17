package com.chat.app.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import com.chat.app.model.ChatMessage;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {

    // In short when any message is sent a client on this /app/sendMessage endpoint it will broadcast the message to every client
    // connected to that endpoint
    @MessageMapping("/sendMessage")         // this is just mapping this message endpoint to this method
    @SendTo("/topic/messages")              // this helps to send the return type of this message to all the clients who were subscribed to this particular topic
     public ChatMessage sendMessage(ChatMessage message){
        System.out.println("Sender: " + message.getSender());
        System.out.println("Content: " + message.getContent());
         return message;
     }

     @GetMapping("/chat")
     public String chat(){
        return "chat";
     }
}
// what this controller class is gonna do it basically will take all the chats coming from the frontend and will broadcast it
// to the users
