package kz.tlegen.bank;

import kz.tlegen.bank.exceptions.InsufficientFundsException;

public class CreditAccount extends BankAccount {
    private final long creditLimit;

    public CreditAccount(
            String accountNumber,
            String ownerName,
            long balance,
            long creditLimit
    ) {
        super(accountNumber, ownerName, balance);
        if (creditLimit <= 0) {
            throw new IllegalArgumentException("credit limit must be greater than 0");
        }
        this.creditLimit = creditLimit;
    }

    @Override
    public void withdraw(long amount) {
        long availableBalance = getAvailableBalance();
        if (amount > availableBalance) {
            throw new InsufficientFundsException("Withdrawal amount exceeds available balance",
                    amount, availableBalance);
        }
        decreaseBalance(amount);
    }

    public long getCreditLimit() {
        return creditLimit;
    }

    public long getAvailableBalance() {
        return Math.addExact(creditLimit, getBalance());
    }
}
