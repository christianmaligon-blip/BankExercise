package samplepackage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BankAccountManagerTest {

  private BankAccountManager bankAccManager;
  private BankAccount bankAcc;

  // Stream captures and original stdout store
  private final PrintStream standardOut = System.out;
  private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

  @BeforeEach
  void setup() {
    bankAccManager = new BankAccountManager();
    bankAcc = new SavingsAccount("Alice");

    // Redirect System.out to capture stream before EACH test
    System.setOut(new PrintStream(outputStreamCaptor));
  }

  @AfterEach
  void cleanup() {
    
  }

  @Order(1)
  @Test
  void testAddAccount() {
    //Arrange
    bankAccManager.addAccount(bankAcc);
    
    //Act and Assert
    assertTrue(bankAccManager.accounts.size() >= 1);
  }

  @Order(2)
  @Test
  void testGetAccount() {
    // Arrange & Act
    bankAccManager.addAccount(bankAcc);
    int id = bankAccManager.getAccount(0); 
    String expectedOutput = "Account ID: " + id; 

    //Assert
    assertEquals(expectedOutput, outputStreamCaptor.toString().trim());
  }

  @Order(3)
  @Test
  void testMaxAccount() {
    for (int i = 1; i <= 100; i++) {
      bankAccManager.addAccount(bankAcc);
    }
    assertTrue(bankAccManager.accounts.size() >= 100);
  }
}