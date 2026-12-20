package pd02;

import java.util.Scanner;

public class BankAccount {
    private String owner;
    private double balance;
    private double operationsCount;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public double getOperationsCount(){
        return operationsCount;
    }

    public boolean deposit(double amount){
        if (amount > 0) {
            balance = balance + amount;
            operationsCount++;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount){
        if (amount > 0 && amount <= balance && amount <= 2000) {
            balance = balance - amount;
            operationsCount++;
            return true;
        }
        return false;
    }

    public boolean transfer(BankAccount receiver, double amount) {
        if (receiver == null || receiver == this) {
            return false;
        }
        if (withdraw(amount)) {
            receiver.deposit(amount);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return  "Imię: " + owner + " \n" + "SALDO:" + " " + balance + "ZŁ";
    }
}
