package kz.tlegen.bank.exceptions;

public class InsufficientFundsException extends RuntimeException {
    private final long requestedAmount;
    private final long availableAmount;

    public InsufficientFundsException(String message, long requestedAmount, long availableAmount) {
        super(message);
        this.requestedAmount = requestedAmount;
        this.availableAmount = availableAmount;
    }

    public long getRequestedAmount() {
        return requestedAmount;
    }

    public long getAvailableAmount() {
        return availableAmount;
    }
}
