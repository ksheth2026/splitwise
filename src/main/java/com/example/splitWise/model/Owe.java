package com.example.splitWise.model;

import lombok.Getter;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
@Getter
public class Owe {
    private String key;
    private String userId1;
    private String userId2;
    private Double amount;

    public Owe(String key, String userId1, String userId2, Double amount) {
        this.key = key;
        this.userId1 = userId1;
        this.userId2 = userId2;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Owe{" +
                "key='" + key + '\'' +
                ", userId1='" + userId1 + '\'' +
                ", userId2='" + userId2 + '\'' +
                ", amount=" + amount +
                '}';
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
