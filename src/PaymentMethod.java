import java.math.BigDecimal;

public interface PaymentMethod {
    boolean pay(BigDecimal amount);   // Try to pay, return success/fail
    String getName();                  // For display purposes
}
