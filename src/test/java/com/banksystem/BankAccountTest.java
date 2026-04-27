package com.banksystem;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankAccountTest {
    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount(100.0);
    }

    @Test
    void testDepositSuccess() {
        account.deposit(50.0);
        assertEquals(150.0, account.getBalance());
    }

    @Test
    void testDepositInvalidAmount() {
        account.deposit(-10.0); 
        assertEquals(100.0, account.getBalance());
    }

    @Test
    void testWithdrawSuccess() {
        boolean result = account.withdraw(40.0);
        assertTrue(result);
        assertEquals(60.0, account.getBalance());
    }

    @Test
    void testWithdrawInsufficientBalance() {
        boolean result = account.withdraw(200.0); 
        assertFalse(result);
        assertEquals(100.0, account.getBalance());
    }

    @Test
    void testWithdrawInvalidAmount() {
        boolean result = account.withdraw(-5.0); 
        assertFalse(result);
        assertEquals(100.0, account.getBalance());
    }
}