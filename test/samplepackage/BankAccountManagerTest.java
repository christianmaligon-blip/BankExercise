package samplepackage;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BankAccountManagerTest {
  BankAccountManager bankAccManager;
  BankAccount bankAcc;
  
  private final static ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
  private final PrintStream standardOut = System.out;
  
  @BeforeAll
  static void setup() {
    System.setOut(new PrintStream(outputStreamCaptor));
  }
  
  @AfterAll
  static void cleanup() {
    System.out.println("Cleanup");
  }
  
  @BeforeEach
  void beforeEachMethod() {
    bankAccManager = new BankAccountManager();
    bankAcc = new SavingsAccount("Alice");
  }
  
  @Order(1)
  @Test
  void testAddAccount() {
    //Arrange and Act
    bankAccManager.addAccount(bankAcc);
    
    //Assert
    assertTrue(bankAccManager.accounts.size() >= 1);
  }
  
  @Order(3)
  @Test
  void testMaxAccount() {
    //Arrange and Act
    for(int i = 1; i <= 100; i++)
    {
      bankAccManager.addAccount(bankAcc);
    }
    
    //Assert
    assertTrue(bankAccManager.accounts.size() >= 100);
  }
  
  @Order(2)
  @Test
  void testGetAccount() {
    //Arrange and Act
    bankAccManager.addAccount(bankAcc);
//    String message = 
    
    //Assert 
//    assertEquals(expectedOutput, outputStreamCaptor.toString().trim());
  }
  
}
