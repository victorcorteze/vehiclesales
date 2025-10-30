package com.example.vehiclesales.exception;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.model.Message;

import java.util.UUID;

/**
 * Exemplo simples de handler para mensagens de "geração de documento".
 * Espera o body JSON com { "type": "generate-doc", "reservationId": "...", ... }
 * Deve ser idempotente (checar se já existe doc gerado para reservationId).
 */
@Component
public class DocumentGenerationHandler implements MessageHandler {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean process(Message message) {
        try {
            String body = message.body();
            JsonNode node = objectMapper.readTree(body);
            String type = node.has("type") ? node.get("type").asText() : "";
            if (!"generate-doc".equals(type)) {
                // Not for this handler
                return false;
            }
            String reservationId = node.has("reservationId") ? node.get("reservationId").asText() : null;
            if (reservationId == null) {
                // Invalid payload
                return true; // delete to avoid poison message
            }
            // Idempotency example: check if doc already generated (pseudo)
            // In real app, check DB/S3 if doc exists for reservationId
            boolean alreadyGenerated = false; // TODO: replace with real check
            if (alreadyGenerated) {
                return true; // nothing to do, delete message
            }

            // Simulate doc generation process
            // - fetch reservation/sale data from DB
            // - render PDF, upload to S3
            // - update Sale/docsUrl
            System.out.println("Generating document for reservationId=" + reservationId + " (fake)");

            // success
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            // Returning false will not delete message; SQS will retry until visibility timeout / DLQ
            return false;
        }
    }
}