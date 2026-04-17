package com.chat.app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/chat")                      // we are defining an endpoint for websocket connection
                .setAllowedOrigins("http://localhost:8080")       //
                .withSockJS();                                    // this makes the app accesible to users who don't have access to socket with the help of sockJs

    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // set Message Broker
        // extract message with / app / sendmessage
        registry.enableSimpleBroker("/topic");   // this is a channel that we are creating here
        registry.setApplicationDestinationPrefixes("/app");     // we are telling server to process the message if we are getiing this from this prefix
    }
}
