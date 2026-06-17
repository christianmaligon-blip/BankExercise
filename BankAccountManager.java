package samplepackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * BankAccountManager class that implements the Bank interface and manages
 * multiple bank accounts.
 */
public class BankAccountManager implements Bank {
  Map<Integer, BankAccount> accounts;
  private int id;

  /**
   * Constructor for BankAccountManager class.
   */
  public BankAccountManager() {
    accounts = new HashMap<Integer, BankAccount>();
    id = 0;
  }

  /**
   * Adds a bank account to the bank.
   *
   * @param account The bank account to be added.
   */
  public void addAccount(BankAccount account) {
    if (accounts.size() > 100) {
      System.out.println(
          "Maximum number of accounts reached. Cannot add more accounts.");
      return;
    }
    accounts.put(id, account);
    System.out.printf("Account added successfully with ID: %d\n", id);
    id++;
  }

  /**
   * Retrieves and displays the details of a bank account based on the provided
   * ID.
   *
   * @param id The ID of the account to be retrieved.
   */
  public void getAccount(int id) {
    if (!accounts.containsKey(id)) {
      System.out.printf("Account with ID %d does not exist.\n", id);
      return;
    }
    System.out.printf(
        "Account ID: " + id + ", Balance: " + accounts.get(id).getBalance());
  }

  /**
   * Lists all the accounts in the bank along with their details.
   */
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
      System.out.printf(
          "Account ID: %d, Account Name: " + ownerName + ", Balance: %.2f\n",
          entry.getKey(), entry.getValue().getBalance());
    }
  }

  /**
   * Filters the transactions in the provided list that have an amount greater
   * than or equal to the specified amount.
   *
   * @param amount The minimum amount for filtering transactions.
   * @param txList The list of transactions to be filtered.
   * @return A list of transactions that meet the filtering criteria.
   */
  public List<Transaction> filterTransactionsAtOrAbove(double amount,
      List<Transaction> txList) {
    return txList.stream()
        .filter(tx -> tx.getAmount() >= amount)
        .peek(tx -> System.out.println(txList.toString()))
        .toList();

  }

  /**
   * Sorts the transactions in the provided list by their amount in ascending
   * order.
   */
  public List<Transaction> sortTransactionsByAmount(List<Transaction> txList) {
    return txList.stream()
        .sorted((tx1, tx2) -> Double.compare(tx1.getAmount(), tx2.getAmount()))
        .peek(tx -> System.out.println(txList.toString()))
        .toList();
  }
}
