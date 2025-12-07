package com.sunrize.it.listener;

import org.springframework.stereotype.Component;

import com.sunrize.it.config.JmsConfig;

import org.springframework.jms.annotation.JmsListener;

@Component
public class MessageListener {

    @JmsListener(destination = JmsConfig.DEMO_QUEUE)
    public void receive(String message) {
        System.out.println("Received message: " + message);
        // TODO: add business logic here
    }
}