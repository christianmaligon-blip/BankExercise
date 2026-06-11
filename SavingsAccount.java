package samplepackage;

public class SavingsAccount extends BankAccount {
	private String ownerName;
	
	public SavingsAccount(String name) {
		ownerName = name;
	}
	
	public String getOwnerName() {
		return ownerName;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount acc1 = new SavingsAccount("Test0"); //Test case 1
		
		acc1.deposit(1000.125); //Test case 2
		
		//acc1.deposit(0); //Test case 3
		
		//acc1.deposit(-500); //Test case 4
		
		//acc1.withdraw(500); //Test case 5
		
		//acc1.withdraw(1500); //Test case 6
		
		//acc1.withdraw(-100); //Test case 7
		
		//acc1.freezeAccount(); //Test case 8
		
		//acc1.deposit(11500); //Test case 8
		
		//acc1.withdraw(500); //Test case 9
		
		//acc1.unfreezeAccount(); //Test case 10
		
		//acc1.withdraw(100); //Test case 10
		
		acc1.getBalance();
	}

}
