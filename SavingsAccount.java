package samplepackage;

public class SavingsAccount extends BankAccount {
	private String ownerName;
	
	public SavingsAccount(String name) {
		ownerName = name;
	}
	
	public String getOwnerName() {
		return ownerName;
	}
}
