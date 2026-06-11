package samplepackage;

import java.util.Map;
import java.util.HashMap;

public class BankAccountManager implements Bank {
	Map<Integer, BankAccount>accounts;
	private int id;
	
	public BankAccountManager() {
		accounts = new HashMap<Integer, BankAccount>();
		id = 0;
	}
	
	public void addAccount(BankAccount account) {
		if(accounts.size() > 100) {
			System.out.println("Maximum number of accounts reached. Cannot add more accounts.");
			return;
		}
		accounts.put(id, account);
		System.out.printf("Account added successfully with ID: %d\n", id);
		id++;
	}
	
	public void getAccount(int id) {
		if (!accounts.containsKey(id)) {
			System.out.printf("Account with ID %d does not exist.\n", id);
			return;
		}
		System.out.printf("Account ID: " + id + ", Balance: " + accounts.get(id).getBalance());
	}
	
	public void listAccounts() {
		if (accounts.isEmpty()) {
			System.out.println("No accounts available.");
			return;
		}
		for (Map.Entry<Integer, BankAccount> entry : accounts.entrySet()) {
			String ownerName = "";
			if (entry.getValue() instanceof SavingsAccount) {
				ownerName = ((SavingsAccount) entry.getValue()).getOwnerName();
			}
			System.out.printf("Account ID: %d, Account Name: " + ownerName + ", Balance: %.2f\n", entry.getKey(), entry.getValue().getBalance());
		}
	}
	
	public static void main(String[] args) {
		BankAccountManager manager = new BankAccountManager(); //Test case 2

		BankAccount acc1 = new SavingsAccount("Alice");
		
		acc1.deposit(1000.125); //Test case 1
		acc1.withdraw(500);
		acc1.getTransactionHistory();
		
		manager.addAccount(acc1); //Test case 3
		manager.addAccount(new SavingsAccount("Test1")); //Test case 4
		manager.listAccounts(); //Test case 5
		
		System.out.println();
	}

}
