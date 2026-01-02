package com.example.splitWise.service;

import com.example.splitWise.model.Owe;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
@Service
public class OweServiceImpl implements OweService {
    Map<String, Owe> keyVsOwe =  new HashMap<>();

    @Override
    public void updateOwe(String userId1, String userId2, double amount) {
        String key = userId1 + "-" + userId2;
        String key2 = userId2 + "-" + userId1;

        Owe owe = keyVsOwe.get(key);
        if(owe == null) {
            owe = keyVsOwe.get(key2);
            amount = amount * -1;
        }

        if(owe == null) {
            owe = new Owe(key2, userId2, userId1, amount);
            keyVsOwe.put(key, owe);
        } else {
            double newAmount = owe.getAmount() + amount;
            owe.setAmount(newAmount);
        }
    }

    @Override
    public List<Owe> getAllOwe() {
        return List.copyOf(keyVsOwe.values());
    }

    @Override
    public void settleUp(String userId1, String userId2, double amount) {
        String key = userId1 + "-" + userId2;
        Owe owe = keyVsOwe.get(key);
        if(owe == null) {
            String key2 = userId2 + "-" + userId1;
            owe = keyVsOwe.get(key2);
            amount = amount * -1;
            if(owe == null) {
                System.out.println("No OWE Found");
                return;
            }
        }

        owe.setAmount(owe.getAmount() + amount);
    }
}
