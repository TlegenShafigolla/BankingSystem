package kz.tlegen.bank;

import kz.tlegen.bank.exceptions.InsufficientFundsException;

public class DebitAccount extends BankAccount {

    public DebitAccount(
            String accountNumber,
            String ownerName,
            long balance
    ) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void withdraw(long amount) {
        if (amount > getBalance()) {
            throw new InsufficientFundsException("amount to withdraw is greater than balance", amount, getBalance());
        }
        decreaseBalance(amount);
    }
}
