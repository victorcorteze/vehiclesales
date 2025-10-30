package com.example.vehiclesales.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.*;

import java.util.List;

@Service
public class SqsService {

    private final SqsClient sqsClient;
    private final String queueUrl;

    public SqsService(SqsClient sqsClient, @Value("${aws.sqs.queueUrl}") String queueUrl) {
        this.sqsClient = sqsClient;
        this.queueUrl = queueUrl;
    }

    public List<Message> receiveMessages(int maxMessages, int waitTimeSeconds) {
        ReceiveMessageRequest req = ReceiveMessageRequest.builder()
                .queueUrl(queueUrl)
                .maxNumberOfMessages(maxMessages)
                .waitTimeSeconds(waitTimeSeconds) // long polling
                .visibilityTimeout(30) // default visibility; handlers may extend
                .build();
        ReceiveMessageResponse res = sqsClient.receiveMessage(req);
        return res.messages();
    }

    public void deleteMessage(String receiptHandle) {
        DeleteMessageRequest req = DeleteMessageRequest.builder()
                .queueUrl(queueUrl)
                .receiptHandle(receiptHandle)
                .build();
        sqsClient.deleteMessage(req);
    }

    public void changeMessageVisibility(String receiptHandle, int visibilityTimeout) {
        ChangeMessageVisibilityRequest req = ChangeMessageVisibilityRequest.builder()
                .queueUrl(queueUrl)
                .receiptHandle(receiptHandle)
                .visibilityTimeout(visibilityTimeout)
                .build();
        sqsClient.changeMessageVisibility(req);
    }

    public String getQueueUrl() {
        return queueUrl;
    }

}