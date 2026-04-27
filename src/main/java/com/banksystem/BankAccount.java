package com.banksystem;

public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.err.println("So tien gui phai lon hon 0");
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.err.println("So tien rut phai lon hon 0");
            return false;
        }
        if (amount <= balance) {
            balance -= amount;
            return true;
        } else {
            System.out.println("So du khong du");
            return false;
        }
    }
}