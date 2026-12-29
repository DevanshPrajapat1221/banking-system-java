package repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import domain.Account;

public class AccountRepository{
    private final Map<String, Account> accountByNumber = new HashMap<>(); 

    public void save(Account account){
        accountByNumber.put(account.getAccountNo(), account);
    }

    public List<Account> findAll() {
        return new ArrayList<>(accountByNumber.values());
    }

    public Optional<Account> findByNumber(String accountNo) {
        return Optional.ofNullable(accountByNumber.get(accountNo)); 
    }

    public List<Account> findByCustomerId(String customerId) {
        List<Account> result = new ArrayList<>();
        for(Account c : accountByNumber.values()){
            if(c.getCustomerId().equals(customerId))
                result.add(c);
        }
       return result;
    }
}