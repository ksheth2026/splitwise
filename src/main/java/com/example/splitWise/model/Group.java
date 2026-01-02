package com.example.splitWise.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * @author kushalsheth
 * @since 02/01/26
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Group {
    private String id;
    private String name;
    private List<String> userIds = new ArrayList<>();
    private List<String> expenseIds = new ArrayList<>();

    public void addUserId(String userId){
        userIds.add(userId);
    }
    public void addExpenseId(String expenseId){
        expenseIds.add(expenseId);
    }

    @Override
    public String toString() {
        return "Group{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", userIds=" + userIds +
                ", expenseIds=" + expenseIds +
                '}';
    }
}
