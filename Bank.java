package samplepackage;

/**
 * Bank interface defines the methods that a bank class should implement.
 */
public interface Bank {
  /**
   * @param account Adds a bank account to the bank.
   */
  void addAccount(BankAccount account);

  /**
   * @param id Removes a bank account from the bank.
   */
  void getAccount(int id);
}
