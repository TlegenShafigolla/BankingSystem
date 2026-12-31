package kz.tlegen.bank;

import kz.tlegen.bank.exceptions.AccountNotFoundException;
import kz.tlegen.bank.exceptions.InsufficientFundsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger =
            LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Application started");

        Bank bank = new Bank(10);
        bank.addAccount(new DebitAccount("001", "Tlegen", 1000));
        bank.addAccount(new CreditAccount("002", "Alex", 500, 1000));
        bank.addAccount(new DebitAccount("003", "Bob", 2000));
        bank.addAccount(new DebitAccount("004", "John", Long.MAX_VALUE));

        executeTransfer(bank, "001", "002", 300);
        executeTransfer(bank, "001", "003", 5000);
        executeTransfer(bank, "001", "999", 100);
        executeTransfer(bank, "002", "003", -500);
        executeTransfer(bank, "001", "001", 100);
        executeTransfer(bank, "003", "004", 500);
        executeTransfer(bank, "002", "001", 1200);

        bank.printAccountsInfo();
        logger.info("Application finished");
    }

    private static void executeTransfer(Bank bank,
                                        String from,
                                        String to,
                                        long amount) {
        try {
            bank.transfer(from, to, amount);
            System.out.printf(
                    "Transfer successful.%nAmount: %d%n", amount);
        } catch (ArithmeticException e) {
            System.out.println("Transfer failed due to balance overflow.");
        } catch (IllegalArgumentException e) {
            logger.warn("Transfer rejected due to invalid arguments");
            System.out.print(e.getMessage());
        } catch (AccountNotFoundException e) {
            logger.warn("Account not found.");
            System.out.print(e.getMessage());
        } catch (InsufficientFundsException e) {
            logger.warn("Transfer rejected due to insufficient funds");
            long missingAmount = e.getRequestedAmount() - e.getAvailableAmount();
            System.out.printf(
                    "Insufficient funds.%n" +
                            "Requested: %d%n" +
                            "Available: %d%n" +
                            "Missing: %d%n",
                    e.getRequestedAmount(), e.getAvailableAmount(), missingAmount
            );
        } catch (RuntimeException e) {
            logger.error("Unexpected error during transfer", e);
            throw e;
        } finally {
            logger.info("Transfer finished.");
            System.out.println("Operation finished.");
        }
    }
}
