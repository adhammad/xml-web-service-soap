package org.example;

import java.util.Date;

public class Account {

    private int accountNumber;
    private double balance;
    private Date CreatedAt;

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Date getCreatedAt() {
        return CreatedAt;
    }

    public void setCreatedAt(Date createdAt) {
        CreatedAt = createdAt;
    }

    public Account(int accountNumber, double balance, Date createdAt) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        CreatedAt = createdAt;
    }

    public Account() {}



}
