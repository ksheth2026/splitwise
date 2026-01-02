package com.example.splitWise;

import com.example.splitWise.model.Expense;
import com.example.splitWise.model.Group;
import com.example.splitWise.model.User;
import com.example.splitWise.service.ExpenseService;
import com.example.splitWise.service.ExpenseServiceImpl;
import com.example.splitWise.service.GroupService;
import com.example.splitWise.service.OweService;
import com.example.splitWise.service.strategy.SplitStrategyType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class SplitWiseApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SplitWiseApplication.class, args);
		OweService oweService = context.getBean(OweService.class);
		GroupService groupService = context.getBean(GroupService.class);
		ExpenseService expenseService = context.getBean(ExpenseService.class);

		User user1 = new User("uid1", "userName1", "user1@gmail.com");
		User user2 = new User("uid2", "userName2", "user2@gmail.com");
		User user3 = new User("uid3", "userName3", "user3@gmail.com");
		User user4 = new User("uid4", "userName4", "user4@gmail.com");

		Group group1 = new Group("gid1", "gName1", List.of(user1.getId(), user2.getId(), user3.getId(), user4.getId()), new ArrayList<>());
		groupService.createGroup(group1);

//		now user1 paid 100₹ and split it equally among group users

		Expense expense = new Expense("eid1", "Pizza", "Pizza at La-pinoz", 1000, user1.getId(), group1.getId(), SplitStrategyType.EQUAL, List.of(), List.of());
		expenseService.createExpense(expense);

		oweService.settleUp(user4.getId(), user1.getId(), -100);
		System.out.println("Owes: " + oweService.getAllOwe());

	}

}
