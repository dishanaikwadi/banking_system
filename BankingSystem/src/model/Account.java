package model;



public class Account {

    private long accountNo;
    private String name;
    private int pin;
    private double balance;
    private String accountType;

    // Default Constructor
    public Account() {
    }

    // Parameterized Constructor
    public Account(long accountNo,
                   String name,
                   int pin,
                   double balance,
                   String accountType) {

        this.accountNo = accountNo;
        this.name = name;
        this.pin = pin;
        this.balance = balance;
        this.accountType = accountType;
    }

    // Getters
    public long getAccountNo() {
        return accountNo;
    }

    public String getName() {
        return name;
    }

    public int getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    // Setters
    public void setAccountNo(long accountNo) {
        this.accountNo = accountNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNo=" + accountNo +
                ", name='" + name + '\'' +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}