package kz.tlegen.bank;

import kz.tlegen.bank.exceptions.AccountNotFoundException;

import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Bank {
    private static final Logger logger =
            LoggerFactory.getLogger(Bank.class);

    private final BankAccount[] accounts;
    private int count;

    public Bank(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be greater than zero");
        }
        this.accounts = new BankAccount[capacity];
        logger.info("Bank created with capacity {}", capacity);
    }

    public boolean addAccount(BankAccount account) {
        if (account == null) {
            logger.warn("Cannot add a null account");
            return false;
        }
        if (count == accounts.length) {
            logger.warn("Bank capacity limit reached");
            return false;
        }
        if (findAccountByNumber(account.getAccountNumber()) != null) {
            logger.warn("Account already exists");
            return false;
        }
        accounts[count++] = account;
        logger.info("Account added. Total accounts: {}", count);

        return true;
    }

    public BankAccount findAccount(String accountNumber) {
        logger.debug("Searching for account");
        BankAccount account = findAccountByNumber(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException(accountNumber);
        }

        return account;
    }

    public BankAccount[] getAccounts() {
        return Arrays.copyOf(accounts, count);
    }

    public void transfer(String from, String to, long amount) {
        logger.debug("Transfer started");
        if (from == null || to == null) {
            throw new IllegalArgumentException("Account numbers must not be null");
        }
        if (from.equals(to)) {
            throw new IllegalArgumentException("Cannot transfer money to the same account");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be greater than zero");
        }

        BankAccount fromAccount = findAccount(from);
        BankAccount toAccount = findAccount(to);

        fromAccount.withdraw(amount);

        try {
            toAccount.deposit(amount);
            logger.info("Transfer completed successfully");
        } catch (ArithmeticException e) {
            fromAccount.deposit(amount);
            logger.error("Transfer failed. Rollback completed", e);
            throw e;
        }
    }

    public void printAccountsInfo() {
        for (int i = 0; i < count; i++) {
            BankAccount account = accounts[i];
            if (account instanceof CreditAccount creditAccount) {
                String additionalInfo = String.format(
                        "%nCredit Limit: %d%nAvailable balance: %d",
                        creditAccount.getCreditLimit(),
                        creditAccount.getAvailableBalance());
                System.out.print(formatAccountInfo(account, "Credit", additionalInfo));
            } else if (account instanceof DebitAccount) {
                System.out.print(formatAccountInfo(account, "Debit", ""));
            }
        }
    }

    private static String formatAccountInfo(BankAccount account, String type, String additionalInfo) {
        return String.format(
                "Account: %s%nOwner: %s%nType: %s%nBalance: %d%s%n---------------------%n",
                account.getAccountNumber(),
                account.getOwnerName(),
                type,
                account.getBalance(),
                additionalInfo
        );
    }

    private BankAccount findAccountByNumber(String accountNumber) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }

        return null;
    }
}
