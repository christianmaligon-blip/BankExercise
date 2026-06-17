package samplepackage;

import java.util.ArrayList;
import java.util.List;

/**
 * BankAccount class represents a bank account with basic functionalities such
 * as deposit, withdraw, freeze/un-freeze account, and transaction history
 * management.
 */
public class BankAccount {
  private double balance;
  private boolean isFrozen;
  List<Transaction> transactionHistory;

  /**
   * Constructs a new BankAccount with an initial balance of 0, not frozen.
   */
  public BankAccount() {
    balance = 0;
    isFrozen = false;
    transactionHistory = new ArrayList<>();
  }

  /**
   * @param amount
   * @throws AccountFrozenException
   * @throws InvalidAmountException
   */
  public void deposit(double amount)
      throws AccountFrozenException, InvalidAmountException {
    try {
      if (isFrozen) {
        throw new AccountFrozenException(
            "Account is FROZEN. Unable to transact.");
      }
      if (amount <= 0) {
        throw new InvalidAmountException(
            "Invalid amount. Must be greater than 0");
      }

      balance += amount;
      transactionHistory.add(new Transaction("Deposit", amount));
      System.out.printf("Amount deposited: %.2f Current balance: %.2f\n",
          amount, balance);

    } catch (AccountFrozenException e) {
      System.out.println(e.getMessage());
    } catch (InvalidAmountException e) {
      System.out.println(e.getMessage());
    }
  }

  /**
   * @param amount specified amount to withdraw from the account.
   * @throws AccountFrozenException     account is frozen and cannot perform
   *                                    transactions.
   * @throws InvalidAmountException     invalid amount (less than or equal to 0)
   *                                    provided for withdrawal.
   * @throws InsufficientFundsException insufficient funds in the account to
   *                                    withdraw.
   */
  public void withdraw(double amount) throws AccountFrozenException,
      InvalidAmountException, InsufficientFundsException {
    try {
      if (isFrozen) {
        throw new AccountFrozenException(
            "Account is FROZEN. Unable to transact.");
      }
      if (amount > balance) {
        throw new InsufficientFundsException(
            "Invalid amount. Must be greater than 0");
      }
      if (amount <= 0) {
        throw new InvalidAmountException(
            "Invalid amount. Must be greater than 0");
      }
      balance -= amount;
      transactionHistory.add(new Transaction("Withdraw", amount));
      System.out.printf("Amount withdrawn: %.2f Current balance: %.2f\n",
          amount, balance);
    } catch (AccountFrozenException e) {
      System.out.println(e.getMessage());
    } catch (InvalidAmountException e) {
      System.out.println(e.getMessage());
    } catch (InsufficientFundsException e) {
      System.out.println(e.getMessage());
    }
  }

  public double getBalance() {
    return balance;
  }

  /**
   * Freezes the account, preventing any transactions from being performed.
   */
  public void freezeAccount() {
    isFrozen = true;
  }

  /**  
   * Un-freezes the account, allowing transactions to be performed again.
   */
  public void unfreezeAccount() {
    isFrozen = false;
  }

  public boolean isFrozen() {
    return isFrozen;
  }

  /**
   * Prints the transaction history of the account.
   */
  public void getTransactionHistory() {
    System.out.println(transactionHistory.toString());
  }

  public List<Transaction> getListTransactionHistory() {
    return transactionHistory;
  }
}
