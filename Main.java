package samplepackage;

/**
 * Main Method
 */
public class Main {
  /**
   * 
   * @param args
   */
  public static void main(String[] args) throws AccountFrozenException,
      InvalidAmountException, InsufficientFundsException {
    BankAccount acc1 = new SavingsAccount("Test0"); // Test case 1

    acc1.deposit(1000.125); // Test case 2

    acc1.deposit(0); // Test case 3

    acc1.deposit(-500); // Test case 4

    acc1.withdraw(500); // Test case 5

    acc1.withdraw(1500); // Test case 6

    acc1.withdraw(-100); // Test case 7

    acc1.freezeAccount(); // Test case 8

    acc1.deposit(11500); // Test case 8

    acc1.withdraw(500); // Test case 9

    acc1.unfreezeAccount(); // Test case 10

    acc1.withdraw(100); // Test case 10

    acc1.getBalance();

    acc1.getTransactionHistory();

    BankAccountManager manager = new BankAccountManager(); // Test case 2

    BankAccount acc2 = new SavingsAccount("Alice");

    acc2.deposit(1000.125); // Test case 1
    acc2.withdraw(500);
    acc2.getTransactionHistory();

    manager.addAccount(acc2); // Test case 3
    manager.addAccount(new SavingsAccount("Test1")); // Test case 4
    manager.listAccounts(); // Test case 5

    manager.filterTransactionsAtOrAbove(200, acc1.getListTransactionHistory());

    manager.sortTransactionsByAmount(acc1.getListTransactionHistory());

  }
}
