package model;

public class Transaction {

	private int transactionId;
    private long accountNo;
    private String transactionType;
    private double amount;

    public Transaction() {
    }

    public Transaction(
            int transactionId,
            long accountNo,
            String transactionType,
            double amount) {

        this.transactionId = transactionId;
        this.accountNo = accountNo;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(
            int transactionId) {
        this.transactionId = transactionId;
    }

    public long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(
            long accountNo) {
        this.accountNo = accountNo;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(
            String transactionType) {
        this.transactionType = transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(
            double amount) {
        this.amount = amount;
    }

}
