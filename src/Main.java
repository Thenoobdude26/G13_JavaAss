import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        // Create a Payment object (treatment RM30 + medicine RM20)
        Payment payment = new Payment(
                new BigDecimal("30.00"),
                new BigDecimal("20.00")
        );

        // Create a BankAccount with RM60 balance
        PaymentMethod bank = new BankAccount(
                "1234567890",
                new BigDecimal("20.00")
        );

        // Show pending amount
        System.out.println("Pending amount: RM " + payment.getPendingAmount());

        // Try to pay
        boolean success = bank.pay(payment.getPendingAmount());

        // Handle result
        if (success) {
            payment.markAsPaid();
            System.out.println("✅ Payment successful!");
            System.out.println("Remaining balance: RM " + ((BankAccount) bank).getBalance());
        } else {
            System.out.println("❌ Not enough balance.");
        }
    }
}
