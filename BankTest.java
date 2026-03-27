package junitDemo.junitBankAssignment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
class BankTest {

	Bank bank;
	@BeforeAll
	static void DBConnOpen() {
		System.out.println("DB connection established");
		assertTrue(true);		
	}
	
	@BeforeEach
	void testNewAcc() {
		bank = new Bank(101, "Aishwariya", "aish@gmail.com", 2000);
        System.out.println("Checking minimum balance before transaction");
        assertTrue(bank.getBalance() >= 1500);	
	}
	
	@Test
    void testDeposit() {
        bank.deposit(500);
        assertEquals(2500, bank.getBalance());
    }

    @Test
    void testWithdraw() {
        boolean result = bank.withdraw(300);
        assertTrue(result);
    }
	
	 @AfterEach
	    void cleanup() {
	        System.out.println("Transaction Cleanup Done");
	    }
	
	 @AfterAll
	    static void DBConnClose() {
	        System.out.println("DB Connection Closed");
	        assertTrue(true);
	 }
}
