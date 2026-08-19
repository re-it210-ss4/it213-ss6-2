package com.pe.ss6b2.dto;

public record TransferResponse(
        String transactionId,
        TransactionStatus status,
        String message
) {
    public enum TransactionStatus {
        SUCCESS,
        FAILED
    }
}
