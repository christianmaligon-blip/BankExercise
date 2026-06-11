package samplepackage;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
	private double balance;
	private boolean isFrozen;
	List <Transaction> transactionHistory;
	
	public BankAccount() {
		balance = 0;
		isFrozen = false;
		transactionHistory = new ArrayList<>();
	}
	
	public void deposit(double amount) {
		if (isFrozen) {
			System.out.println("Account is FROZEN. Unable to transact.\\n");
			return;
		}
		if (amount <= 0) {
			System.out.printf("Amount deposited: %.1f Invalid amount. Must be greater than 0\n", amount);
			return;
		}
		balance += amount;
		transactionHistory.add(new Transaction("Deposit", amount));
		System.out.printf("Amount deposited: %.2f Current balance: %.2f\n", amount, balance);
	}
	
	public void withdraw(double amount) {
		if (isFrozen) {
			System.out.println("Account is FROZEN. Unable to transact.\n");
			return;
		}
		if (amount > balance) {
			System.out.printf("Amount withdrawn: %.2f Insufficient funds. Current balance: %.2f\n", amount, balance);
			return;
		}
		if (amount <= 0) {
			System.out.printf("Amount withdrawn: %.1f Invalid amount. Must be greater than 0\n", amount);
			return;
		}
		balance -= amount;
		transactionHistory.add(new Transaction("Withdraw", amount));
		System.out.printf("Amount withdrawn: %.2f Current balance: %.2f\n", amount, balance);
	}
	
	public double getBalance() {		
		return balance;
	}
	
	public void freezeAccount() {
		isFrozen = true;
	}
	
	public void unfreezeAccount() {
		isFrozen = false;
	}
	
	public boolean isFrozen()
	{
		return isFrozen;
	}
	
	public void getTransactionHistory() {
		System.out.println(transactionHistory.toString());
	}
}
