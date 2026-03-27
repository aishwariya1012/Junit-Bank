package junitDemo.junitBankAssignment;

public class Bank {

    private int balance;
    private int account;
    private String name;
    private String email;

   
    public Bank(int account, String name, String email, int balance) {
        this.account = account;
        this.name = name;
        this.email = email;
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int getAccount() {
        return account;
    }

    public void setAccount(int account) {
        this.account = account;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void deposit(int amount) {
        balance=balance+amount;
    }

    public boolean withdraw(int amount) {

        if(balance-amount>=1500) {
            balance=balance-amount;
            return true;
        }
        return false;
    }

    public boolean openAccount(int amount) {

        if(amount>=1500) {
            balance=amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Bank [account=" + account + ", name=" + name + 
               ", email=" + email + ", balance=" + balance + "]";
    }

}