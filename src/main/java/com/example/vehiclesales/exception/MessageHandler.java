package com.example.vehiclesales.exception;

import software.amazon.awssdk.services.sqs.model.Message;

public interface MessageHandler {
    boolean process(Message message);
}