package model;

import enums.TransactionType;

import java.math.BigDecimal;
import java.util.Objects;

public class Transaction
{
    private String id;
    BigDecimal amount;
    String date;
    String type;
    BankAccount fromBankAccount;
    BankAccount toBankAccount;

    public Transaction(String id, BigDecimal amount, String date, TransactionType type
            , BankAccount fromBankAccount, BankAccount toBankAccount)
    {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.type = type.getValue();
        this.fromBankAccount = fromBankAccount;
        this.toBankAccount = toBankAccount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BankAccount getFromBankAccount() {
        return fromBankAccount;
    }
    public void setFromBankAccount(BankAccount fromBankAccount) {
        this.fromBankAccount = fromBankAccount;
    }

    public BankAccount getToBankAccount() {
        return toBankAccount;
    }
    public void setToBankAccount(BankAccount toBankAccount) {
        this.toBankAccount = toBankAccount;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", amount=" + amount +
                ", date='" + date + '\'' +
                ", type='" + type + '\'' +
                ", fromBankAccount=" + fromBankAccount +
                ", toBankAccount=" + toBankAccount +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Transaction that = (Transaction) object;
        return Objects.equals(id, that.id) && Objects.equals(amount, that.amount) && Objects.equals(date, that.date) && Objects.equals(type, that.type) && Objects.equals(fromBankAccount, that.fromBankAccount) && Objects.equals(toBankAccount, that.toBankAccount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, amount, date, type, fromBankAccount, toBankAccount);
    }
}
