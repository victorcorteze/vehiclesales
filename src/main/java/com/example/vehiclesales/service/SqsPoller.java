package com.example.vehiclesales.service;

import com.example.vehiclesales.exception.MessageHandler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sqs.model.Message;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.util.List;
import java.util.concurrent.*;

@Service
public class SqsPoller {

    private final SqsService sqsService;
    private final List<MessageHandler> handlers;
    private final ScheduledExecutorService scheduler;
    private final int pollIntervalMs;
    private final int maxMessages;

    private final ConcurrentMap<String, Integer> failureCounts = new ConcurrentHashMap<>();

    public SqsPoller(SqsService sqsService,
                     List<MessageHandler> handlers,
                     @Value("${aws.sqs.pollIntervalMs:5000}") int pollIntervalMs,
                     @Value("${aws.sqs.maxMessages:5}") int maxMessages) {
        this.sqsService = sqsService;
        this.handlers = handlers;
        this.pollIntervalMs = pollIntervalMs;
        this.maxMessages = maxMessages;
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
    }

    @PostConstruct
    public void start() {
        scheduler.scheduleWithFixedDelay(this::pollOnce, 0, pollIntervalMs, TimeUnit.MILLISECONDS);
    }

    @PreDestroy
    public void stop() {
        scheduler.shutdown();
    }

    private void pollOnce() {
        try {
            List<Message> messages = sqsService.receiveMessages(maxMessages, 10); // waitTimeSeconds = 10
            if (messages == null || messages.isEmpty()) return;

            for (Message msg : messages) {
                boolean processed = false;
                for (MessageHandler handler : handlers) {
                    try {
                        if (handler.process(msg)) {
                            processed = true;
                            break;
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

                if (processed) {
                    sqsService.deleteMessage(msg.receiptHandle());
                    failureCounts.remove(msg.messageId());
                } else {
                    int fails = failureCounts.getOrDefault(msg.messageId(), 0) + 1;
                    failureCounts.put(msg.messageId(), fails);
                    System.err.println("Message not processed (id=" + msg.messageId() + "), failureCount=" + fails);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}