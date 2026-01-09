package Service;

import model.BankAccount;
import model.Customer;
import model.Transaction;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class BankAccountService
{
     private Set<Customer> customers = new HashSet<>();
     // Add a new customer
     public void addCustomer(Customer customer) {
         if (customer == null || customer.getId()== null) {
             throw new IllegalArgumentException("Customer cannot be null");
         }
         customers.add(customer);
    }

    // Add a bank account to a specific customer by customer ID
    public boolean addAccountToCustomer(String customerId, BankAccount account)
    {
        if (customerId == null || account == null) {
            throw new IllegalArgumentException("Customer ID and Bank Account cannot be null");
        }
          for(Customer customer : customers)
          {
              if (customer.getId().equalsIgnoreCase(customerId))
              {
                  customer.getBankAccounts().add(account);

                  return true;
              }
          }
          return false;
    }

    //Calculate total Balance each BankAccount
    public BigDecimal CalculateTotalBalance(BankAccount bankAccount)
    {
         if (bankAccount ==  null || bankAccount.getAccountNumber() == null)
         {
             throw new IllegalArgumentException("Bank Account or Account Number cannot be null");
         }

        return bankAccount.getBalance();
    }

    // Calculate total Amount of Transction DepositeType
    public BigDecimal CalculateTotalDepositAmount(BankAccount bankAccount ,String type) {

         if (bankAccount == null || bankAccount.getAccountNumber() == null) {
             throw new IllegalArgumentException("Bank Account or Account Number cannot be null");
         }

        return bankAccount.getTransactions()
                 .stream()
                .filter(transaction -> transaction.getType().equalsIgnoreCase(type))
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
     }

        // Find the transaction with the maximum amount
     public Transaction findMaxTransactionAmount(BankAccount bankAccount)
     {
         return bankAccount.getTransactions().stream()
                 .max(Comparator.comparing(Transaction::getAmount))
                 .orElse(null);
     }
     // Count the number of transactions by type
     public Map<String, Long> counterTransactionDependByType(BankAccount bankAccount) {

         return bankAccount.getTransactions()
                 .stream()
                 .collect(Collectors.groupingBy(Transaction::getType, Collectors.counting()));

     }
}
