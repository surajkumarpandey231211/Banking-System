package main;

import service.BankService;
import util.InputUtil;

public class Main {

    public static void main(String[] args) {

        BankService bank = new BankService();

        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Exit");

            int choice = InputUtil.sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = InputUtil.sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double bal = InputUtil.sc.nextDouble();

                    int id = bank.createAccount(name, bal);
                    System.out.println("Account Created. ID = " + id);
                    break;

                case 2:
                    System.out.print("Enter Account ID: ");
                    bank.viewAccount(InputUtil.sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int dId = InputUtil.sc.nextInt();
                    System.out.print("Amount: ");
                    bank.deposit(dId, InputUtil.sc.nextDouble());
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int wId = InputUtil.sc.nextInt();
                    System.out.print("Amount: ");
                    bank.withdraw(wId, InputUtil.sc.nextDouble());
                    break;

                case 5:
                    System.out.print("From ID: ");
                    int f = InputUtil.sc.nextInt();
                    System.out.print("To ID: ");
                    int t = InputUtil.sc.nextInt();
                    System.out.print("Amount: ");
                    bank.transfer(f, t, InputUtil.sc.nextDouble());
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}