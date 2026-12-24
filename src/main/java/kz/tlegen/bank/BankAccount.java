package kz.tlegen.bank;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BankAccount {
    private final String accountNumber;
    private final String ownerName;
    private long balance;

    protected BankAccount(String accountNumber, String ownerName, long balance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Invalid account number");
        }
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Invalid owner name");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Invalid balance");
        }
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public final void deposit(long amount) {
        validateAmount(amount);
        this.balance = Math.addExact(this.balance, amount);
    }

    protected final void decreaseBalance(long amount) {
        validateAmount(amount);
        balance -= amount;
    }

    public abstract void withdraw(long amount);

    public long getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    @Override
    public String toString() {
        String maskedNumber = maskAccountNumber(this.accountNumber);
        return String.format("BankAccount{account='%s', balance=%d}", maskedNumber, this.balance);
    }

    private static String maskAccountNumber(String number) {
        if (number.length() <= 4) {
            return "****";
        }

        return "****" + number.substring(number.length() - 4);
    }

    private static void validateAmount(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }
    }

    private static final Logger logger =
            LoggerFactory.getLogger(BankAccount.class);
}
