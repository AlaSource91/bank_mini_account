package model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class BankAccount
{
    private String accountNumber;
    private BigDecimal balance;
    List<Transaction> transactions;

    public BankAccount(String accountNumber, BigDecimal initialBalance)
    {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.transactions = new java.util.ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", transactions=" + transactions +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        BankAccount that = (BankAccount) object;
        return Objects.equals(accountNumber, that.accountNumber) && Objects.equals(balance, that.balance) && Objects.equals(transactions, that.transactions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber, balance, transactions);
    }
}
