package system;
import java.math.BigDecimal;
import java.util.UUID;

public class Payment {
    
    public enum PaymentType {
        CARD,
        BANK_TRANSFER,
        PAYPAL
    }

    public enum PaymentStatus {
        PENDING,
        COMPLETED,
        FAILED,
        REFUNDED
    }

    private final UUID paymentId;
    private final Booking booking;
    private BigDecimal amount;
    private PaymentType paymentType;
    private PaymentStatus paymentStatus;

    public Payment(Booking pBooking, BigDecimal pAmount,
        PaymentType pPaymentType, PaymentStatus pPaymentStatus){
            
            paymentId = UUID.randomUUID();
            booking = pBooking;
            amount = pAmount;
            paymentType = pPaymentType;
            paymentStatus = pPaymentStatus;
        }
        
        public UUID getPaymentId(){
            return paymentId;
        }
        public Booking getBooking(){
            return booking;
        }
        public BigDecimal getAmount(){
            return amount;
        }
        public PaymentType getPaymentType(){
            return paymentType;
        }
        public PaymentStatus getPaymentStatus(){
            return paymentStatus;
        }
        
        public void setAmount(BigDecimal newAmount){
            amount = newAmount;
        }
        public void setPaymentType(PaymentType newPaymentType){
            paymentType = newPaymentType;
        }
        public void setPaymentStatus(PaymentStatus newPaymentStatus){
            paymentStatus = newPaymentStatus;
        }
}
