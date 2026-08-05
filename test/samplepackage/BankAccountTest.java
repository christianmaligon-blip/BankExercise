package samplepackage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BankAccountTest {
  BankAccount bankAcc;
  
  @BeforeAll
  static void setup() {
    System.out.println("Setup");
  }
  
  @AfterAll
  static void cleanup() {
    System.out.println("Cleanup");
  }
  
  @BeforeEach
  void beforeEachMethod() {
    bankAcc = new SavingsAccount("Alice");
  }
  
  @Order(1)
  @DisplayName("Test 1")
  @Test
  void testValidDeposit_400_400() throws Exception {
    //Arrange
    double deposit = 400.00;
    
    //Act
    bankAcc.deposit(deposit);
    
    //Assert
    assertEquals(bankAcc.getBalance(), deposit);
  }
  
  @Order(2)
  @Test
  void testDepositFrozenAcc() {
    //Arrange and Act
    bankAcc.freezeAccount();
    
    //Assert
    AccountFrozenException exception = assertThrows(AccountFrozenException.class, () -> {
      bankAcc.deposit(200);
    });
    assertTrue(bankAcc.isFrozen());
    
  }

  @Order(4)
  @Test
  void testIsFrozen() {
    //Arrange and Act
    bankAcc.freezeAccount();
    
    //Assert
    assertTrue(bankAcc.isFrozen());
  }
  
  @Order(4)
  @Test
  void testUnfrozen() {
    //Arrange and Act
    bankAcc.unfreezeAccount();
    
    //Assert
    assertFalse(bankAcc.isFrozen());
  }
  
  @Order(2)
  @Test
  void testInvalidDeposit_neg100_Invalid() {
    //Arrange
    double deposit = -100.00;
    String message = "Invalid amount. Must be greater than 0";
    
    //Act
    InvalidAmountException exception = assertThrows(InvalidAmountException.class, () -> 
    { bankAcc.deposit(deposit);});
    
    //Assert
    assertEquals(message, exception.getMessage());
  }
  
  @Order(3)
  @Test
  void testValidWithdraw_400_0() throws Exception {
    //Arrange
    double moneyDeposited = 400.00;
    double moneyWithdrawn = 200.00;
    double moneyLeft = 200;
    
    //Act
    bankAcc.deposit(moneyDeposited);
    bankAcc.withdraw(moneyWithdrawn);
    
    //Assert
    assertEquals(bankAcc.getBalance(), moneyLeft);
  }
  
  @Order(6)
  @Test
  void testInvalidWithdraw_neg100_Invalid() {
    //Arrange
    double withdraw = -100.00;
    String message = "Invalid amount. Must be greater than 0";
    
    //Act
    InvalidAmountException exception = assertThrows(InvalidAmountException.class, () -> 
    { bankAcc.withdraw(withdraw);});
    
    //Assert
    assertEquals(message, exception.getMessage());
  }
  
  @Order(7)
  @Test
  void testInsufficientWithdraw_100_Invalid() {
    //Arrange
    double withdraw = 1000.00;
    String message = "Insufficient amount";
    
    //Act
    InsufficientFundsException exception = assertThrows(InsufficientFundsException.class, () -> 
    { bankAcc.withdraw(withdraw);});
    
    //Assert
    assertEquals(message, exception.getMessage());
  }
  
  @Order(5)
  @Test
  void testWithdrawFrozenAcc() {
    //Arrange and Act
    bankAcc.freezeAccount();
    String message = "Account is FROZEN. Unable to transact.";
    
    //Act
    AccountFrozenException exception = assertThrows(AccountFrozenException.class, () -> {
      bankAcc.withdraw(200);
    });
    
    //Assert
    assertEquals(message, exception.getMessage());
  }
  
  
}
