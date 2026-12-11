package com.bank;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    @Test
    void shouldDepositMoney() {

        // Arrange
        BankAccount account = new BankAccount("78945", "Diego Armando Maradona");

        // Act
        account.deposit(new BigDecimal("100"));

        //Assert
        assertEquals(0, new BigDecimal("100").compareTo(account.getBalance()));
    }

    @Test
    void shouldNotDepositNegativeAmount() {
        // Arrange
        BankAccount account = new BankAccount("78945", "Diego Armando Maradona");

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(new BigDecimal("-50"));
        });
    }

    @Test
    void shouldNotWithdrawMoreThanAvailableBalance() {
        // Arrange
        BankAccount account = new BankAccount("78945", "Diego Armando Maradona");

        // Act & Assert
        assertThrows(InsufficientFundsException.class, () -> {
            account.withdraw(new BigDecimal("100"));
        });
    }

    @Test
    void shouldWithdrawMoneyWhenSufficientBalance() throws InsufficientFundsException {
        // Arrange
        BankAccount account = new BankAccount("78945", "Diego Armando Maradona");

        // Act
        account.deposit(new BigDecimal("100"));
        account.withdraw(new BigDecimal("40"));

        // Assert
        assertEquals(0, new BigDecimal("60").compareTo(account.getBalance()));
    }

    @Test
    void shouldNotWithdrawNegativeAmount() {

        // Arrange
        BankAccount account = new BankAccount("78945", "Diego Armando Maradona");

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(new BigDecimal("-50"));
        });
    }

    @Test
    void shouldNotWithdrawZeroAmount() {

        // Arrange
        BankAccount account = new BankAccount("78945", "Diego Armando Maradona");

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(new BigDecimal("0"));
        });
    }

    @Test
    void shouldHandleMultipleTransactions() throws InsufficientFundsException {

        // Arrange
        BankAccount account = new BankAccount("78945", "Diego Armando Maradona");

        // Act
        account.deposit(new BigDecimal("200"));
        account.withdraw(new BigDecimal("50"));
        account.deposit(new BigDecimal("100"));
        account.withdraw(new BigDecimal("30"));

        // Assert
        assertEquals(0, new BigDecimal("220").compareTo(account.getBalance()));
    }
}
