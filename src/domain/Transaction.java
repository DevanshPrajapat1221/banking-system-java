package domain;

import java.time.LocalDateTime;

public class Transaction {
    private String id; 
    private String accountNo; 
    private Double amount; 
    private LocalDateTime timestamp; 
    private String note; 
    private Type type;


    public Transaction(String accountNo,Double amount, String id,String note,  LocalDateTime timestamp, Type type) {
        this.id = id;
        this.accountNo = accountNo;
        this.amount = amount;
        this.timestamp = timestamp;
        this.note = note;
        this.type = type;
    }


    public String getId() {
        return id;
    }


    public String getAccountNo() {
        return accountNo;
    }


    public Double getAmount() {
        return amount;
    }


    public LocalDateTime getTimestamp() {
        return timestamp;
    }


    public String getNote() {
        return note;
    }


    public Type getType() {
        return type;
    }


    public void setId(String id) {
        this.id = id;
    }


    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }


    public void setAmount(Double amount) {
        this.amount = amount;
    }


    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }


    public void setNote(String note) {
        this.note = note;
    }


    public void setType(Type type) {
        this.type = type;
    } 

    

}
