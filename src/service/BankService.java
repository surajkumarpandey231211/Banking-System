package service;

import dao.AccountDAO;
import model.Account;

public class BankService {

    AccountDAO dao = new AccountDAO();

    public int createAccount(String name, double balance) {
        return dao.createAccount(new Account(name, balance));
    }

    public void viewAccount(int id) {
        Account acc = dao.getAccount(id);
        if (acc != null) {
            System.out.println("ID: " + acc.getId());
            System.out.println("Name: " + acc.getName());
            System.out.println("Balance: " + acc.getBalance());
        } else {
            System.out.println("Account not found");
        }
    }

    public void deposit(int id, double amount) {
        Account acc = dao.getAccount(id);
        if (acc != null) {
            double newBal = acc.getBalance() + amount;
            dao.updateBalance(id, newBal);
            System.out.println("Deposit successful!");
        }
    }

    public void withdraw(int id, double amount) {
        Account acc = dao.getAccount(id);
        if (acc != null) {
            if (acc.getBalance() >= amount) {
                dao.updateBalance(id, acc.getBalance() - amount);
                System.out.println("Withdraw successful!");
            } else {
                System.out.println("Insufficient balance");
            }
        }
    }

    public void transfer(int fromId, int toId, double amount) {
        Account from = dao.getAccount(fromId);
        Account to = dao.getAccount(toId);

        if (from != null && to != null && from.getBalance() >= amount) {

            dao.updateBalance(fromId, from.getBalance() - amount);
            dao.updateBalance(toId, to.getBalance() + amount);

            System.out.println("Transfer successful!");
        } else {
            System.out.println("Transfer failed");
        }
    }
}