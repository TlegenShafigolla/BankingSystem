package kz.tlegen.bank;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BankAccount {
    private static final Logger logger =
            LoggerFactory.getLogger(BankAccount.class);
    public static final String AMOUNT_MUST_BE_GREATER_THAN_ZERO = "Amount must be greater than zero";

    private final String accountNumber;
    private final String ownerName;
    private long balance;

    protected BankAccount(String accountNumber, String ownerName, long balance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            logger.warn("Account number is null or blank");
            throw new IllegalArgumentException("Invalid account number");
        }
        if (ownerName == null || ownerName.isBlank()) {
            logger.warn("Owner name is null or blank");
            throw new IllegalArgumentException("Invalid owner name");
        }
        if (balance < 0) {
            logger.warn("Initial balance cannot be negative");
            throw new IllegalArgumentException("Invalid balance");
        }
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public final void deposit(long amount) {
        validateAmount(amount);
        this.balance = Math.addExact(this.balance, amount);
        logger.info("Deposit completed successfully");
    }

    protected final void decreaseBalance(long amount) {
        validateAmount(amount);
        balance -= amount;
        logger.info("Decreased {}", amount);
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
        return String.format("BankAccount{account='%s'}", maskedNumber);
    }

    private static String maskAccountNumber(String number) {
        if (number.length() <= 4) {
            return "****";
        }

        return "****" + number.substring(number.length() - 4);
    }

    private static void validateAmount(long amount) {
        if (amount <= 0) {
            logger.warn(AMOUNT_MUST_BE_GREATER_THAN_ZERO);
            throw new IllegalArgumentException(
                    AMOUNT_MUST_BE_GREATER_THAN_ZERO
            );
        }
    }
}
