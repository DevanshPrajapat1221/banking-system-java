package app;

import java.util.Scanner;

import service.BankService;
import service.impl.BankServiceImpl;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to Console Bank");
        BankService bankService = new BankServiceImpl(); 
        Scanner sc = new Scanner(System.in); 
        boolean run = true; 
        while (run) {
             System.out.println("""
                    1. Open Account
                    2. Deposit
                    3. Withdraw
                    4. Transfer
                    5. Account Statement
                    6. List Accounts
                    7. Search Accounts By Customer Name
                    0. Exit
                """);
                System.out.print("Choose: ");
                String choice = sc.nextLine().trim();
                System.out.println("Choice : " + choice);
                switch (choice ) {
                    case "1" -> openAccount(sc, bankService); 
                    case "2" -> deposit(sc, bankService); 
                    case "3" -> withdraw(sc, bankService); 
                    case "4" -> trasnfer(sc, bankService); 
                    case "5" -> statement(sc, bankService); 
                    case "6" -> listAccounts(sc, bankService); 
                    case "7" -> searchAccounts(sc, bankService);
                    case "0" ->  run = false; 
                    
                }
            }
        

    }

    private static void openAccount(Scanner sc, BankService bankService) {
       System.out.println("Customer Name: ");
       String name = sc.nextLine().trim(); 
       System.out.println("Customer Email: ");
       String email = sc.nextLine().trim(); 
       System.out.println("Account Type (Savings/Current): ");
       String type = sc.nextLine().trim(); 
       System.out.println("Initial deposit (optional, blank for 0): ");
       String amountStr = sc.nextLine().trim(); 
       Double initial = Double.valueOf(amountStr); 
       String accountNo = bankService.openAccount(name, email, type);
       if(initial > 0)
            bankService.deposit(accountNo, initial, "Initial Deposit");
       System.out.println("Account Opened" + accountNo);
    }

    private static void deposit(Scanner sc, BankService bankService) {
        System.out.println("Account Number : ");
        String accountNo = sc.nextLine().trim(); 
        System.out.println("Amount : ");
        Double amount = Double.valueOf(sc.nextLine().trim()); 
        bankService.deposit(accountNo, amount, "Deposit");
        System.out.println("Amount Deposited");
        
    }

    private static void withdraw(Scanner sc, BankService bankService) {
        System.out.println("Account Number : ");
        String accountNo = sc.nextLine().trim(); 
        System.out.println("Amount : ");
        Double amount = Double.valueOf(sc.nextLine().trim()); 
        bankService.withdraw(accountNo, amount, "Withdrawal");
        System.out.println("Amount Withdrawn");
    }

    private static void trasnfer(Scanner sc, BankService bankService) {
       System.out.println("From Account: ");
       String from = sc.nextLine().trim(); 
       System.out.println("To Account: ");
       String to = sc.nextLine().trim(); 
       System.out.println("Amount : ");
       Double amount = Double.valueOf(sc.nextLine().trim()); 
       bankService.transfer(from, to, amount, "trasnfer"); 
    }

    private static void statement(Scanner sc, BankService bankService) {
        System.out.println("Account Number: ");
        String account = sc.nextLine().trim(); 
        bankService.getStatement(account).forEach(t -> {
            System.out.println(t.getTimestamp() + " | " + t.getType() + " | " + t.getAmount() + " | " + t.getNote());
        });
        
    }

    private static void listAccounts(Scanner sc, BankService bankService) {
        bankService.listAccounts().forEach(a -> {
            System.out.println(a.getAccountNo() + " | " + a.getAccountType() + " | " + a.getBalance());
        });
    }

    private static void searchAccounts(Scanner sc, BankService bankService) {
        System.out.println("Customer name contains : ");
        String q = sc.nextLine().trim(); 
        bankService.searchAccountsByCustomerName(q).forEach(account -> 
            System.out.println(account.getAccountNo() + " | " + account.getAccountType() + " | " + account.getBalance())
        );
    }

    

    
   
}
