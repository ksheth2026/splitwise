package com.example.splitWise.service;

import com.example.splitWise.model.Owe;

import java.util.List;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
public interface OweService {
    public void updateOwe(String userId1, String userId2, double amount);
    public List<Owe> getAllOwe();
    public void settleUp(String userId1, String userId2, double amount);
}
