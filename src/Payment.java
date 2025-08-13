import java.math.BigDecimal;

public class Payment {
    private BigDecimal treatmentFee;
    private BigDecimal medicineFee;
    private BigDecimal pendingAmount;
    private boolean isPaid;

    public Payment(BigDecimal treatmentFee, BigDecimal medicineFee) {
        this.treatmentFee = treatmentFee;
        this.medicineFee = medicineFee;
        this.pendingAmount = treatmentFee.add(medicineFee);
        this.isPaid = false;
    }

    public BigDecimal getPendingAmount() {
        return pendingAmount;
    }

    public void markAsPaid() {
        this.isPaid = true;
        this.pendingAmount = BigDecimal.ZERO;
    }

    public boolean isPaid() {
        return isPaid;
    }
}
