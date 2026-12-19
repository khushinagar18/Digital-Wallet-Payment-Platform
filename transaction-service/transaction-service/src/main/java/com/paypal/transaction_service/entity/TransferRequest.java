package com.paypal.transaction_service.entity;

public class TransferRequest {
    private String senderName;

    private String receiverName;

    private double amount;

    public TransferRequest(String senderName, String receiverName, double amount) {
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.amount = amount;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
