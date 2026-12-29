package domain;

public class Account {
    private String accountNo; 
    private String accountType; 
    private String customerId; 
    private Double balance;


    public Account(String accountNo, String accountType, String customerId, Double balance) {
        this.accountNo = accountNo;
        this.accountType = accountType;
        this.customerId = customerId;
        this.balance = balance;
    }


    public String getAccountNo() {
        return accountNo;
    }


    public String getAccountType() {
        return accountType;
    }


    public String getCustomerId() {
        return customerId;
    }


    public Double getBalance() {
        return balance;
    }


    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }


    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }


    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }


    public void setBalance(Double balance) {
        this.balance = balance;
    } 

}
