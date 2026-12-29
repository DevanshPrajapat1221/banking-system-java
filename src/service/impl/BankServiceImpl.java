package service.impl;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import domain.Account;
import domain.Customer;
import domain.Transaction;
import domain.Type;
import repository.AccountRepository;
import repository.CustomerRepository;
import repository.TransactionRepository;
import service.BankService;

public class BankServiceImpl implements BankService {
    private final AccountRepository accountRepository = new AccountRepository(); 
    private final TransactionRepository transactionRepository = new TransactionRepository();
    private final CustomerRepository customerRepository = new CustomerRepository(); 
    @Override
    public String openAccount(String name, String email, String accountType) {
        String customerId = UUID.randomUUID().toString(); 
        String accountNo = getAccountNo();

        Customer c = new Customer(name, email, customerId);
        customerRepository.save(c); 

        Account account = new Account(accountNo, accountType, customerId, (double) 0);

        accountRepository.save(account);
        return accountNo; 
    }
    private String getAccountNo() {
        int size = accountRepository.findAll().size() + 1; 
        return String.format("AC%06d", size);
    }
    @Override
    public List<Account> listAccounts() {
        return accountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNo))
                .collect(Collectors.toList());
    }
    @Override
    public void deposit(String accountNo, Double amount, String note) {
        Account account = accountRepository.findByNumber(accountNo).
            orElseThrow(() -> new RuntimeException("Account not found " + accountNo)); 
        account.setBalance(account.getBalance() + amount); 
        Transaction transaction = new Transaction(account.getAccountNo(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.DEPOSIT);
        transactionRepository.add(transaction); 
    }
    @Override
    public void withdraw(String accountNo, Double amount, String note) {
        Account account = accountRepository.findByNumber(accountNo).
            orElseThrow(() -> new RuntimeException("Account not found " + accountNo)); 
        if (account.getBalance().compareTo(amount) < 0) 
            throw new  RuntimeException("Insufficient Balance"); 
        account.setBalance(account.getBalance() - amount); 
        Transaction transaction = new Transaction(account.getAccountNo(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.WITHDRAW);
        transactionRepository.add(transaction);
    }
    @Override
    public void transfer(String fromAcc, String toAcc, Double amount, String note) {
        if(fromAcc.equals(toAcc))
            throw new RuntimeException("You cannot trasnfer to your own account.");
        Account from = accountRepository.findByNumber(fromAcc).
            orElseThrow(() -> new RuntimeException("Account not found " + fromAcc));
        Account to = accountRepository.findByNumber(toAcc).
            orElseThrow(() -> new RuntimeException("Account not found " + toAcc));
        if (from.getBalance().compareTo(amount) < 0) 
            throw new RuntimeException("Insufficient Balance"); 

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount); 

        Transaction fromTransaction = new Transaction(from.getAccountNo(), amount,
             UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.TRASNFER_OUT);
        transactionRepository.add(fromTransaction);

        Transaction toTransaction = new Transaction(to.getAccountNo(), amount,
             UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.TRASNFER_IN);
        transactionRepository.add(toTransaction);
        
    }
    @Override
    public List<Transaction> getStatement(String account) {
       return transactionRepository.findByAccount(account).stream()
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .collect(Collectors.toList()); 
    }
    @Override
    public List<Account> searchAccountsByCustomerName(String q) {
        String query = (q == null) ? "" : q.toLowerCase(); 
        List<Account> result = new ArrayList<>();
        for(Customer c : customerRepository.findAll()){
            if(c.getName().toLowerCase().contains(query))
                result.addAll(accountRepository.findByCustomerId(c.getId()));
        }
        result.sort(Comparator.comparing(Account::getAccountNo));
        return result; 
    }
   

    

    
} 
