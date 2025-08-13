import java.math.BigDecimal;

public class BankAccount implements PaymentMethod {
    private String accountNumber;
    private BigDecimal balance;

    public BankAccount(String accountNumber, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    @Override
    public boolean pay(BigDecimal amount) {
        if (balance.compareTo(amount) < 0) {
            return false; // Not enough balance
        }
        balance = balance.subtract(amount);
        return true;
    }

    @Override
    public String getName() {
        return "Bank Account: " + accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
