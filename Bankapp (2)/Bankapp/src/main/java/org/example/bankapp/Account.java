package org.example.bankapp;

import java.util.ArrayList;

public class Account {

    private String owner;
    private double balance;
    private ArrayList<String> history = new ArrayList<>();

    public Account(String owner, double balance) {
        this.owner   = owner;
        this.balance = balance;
        history.add("افتتاح حساب با موجودی: " + balance + " تومان");
    }

    public void deposit(double amount) {
        balance += amount;
        history.add("واریز: " + amount + " | موجودی: " + balance);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        history.add("برداشت: " + amount + " | موجودی: " + balance);
        return true;
    }

    public String getOwner()              { return owner; }
    public double getBalance()            { return balance; }
    public ArrayList<String> getHistory() { return history; }

    @Override
    public String toString() {
        return owner + "  |  " + balance + " تومان";
    }
}