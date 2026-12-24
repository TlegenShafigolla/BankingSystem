package kz.tlegen.bank.exceptions;

public class AccountNotFoundException extends RuntimeException {
    private final String accountNumber;

    public AccountNotFoundException(String accountNumber) {
        super(String.format("Account with number %s was not found.", accountNumber));
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
