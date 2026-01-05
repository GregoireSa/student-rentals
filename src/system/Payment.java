package system;
import java.math.BigDecimal;
import java.util.UUID;

public class Payment {
    
    public enum PaymentType {
        CARD,
        BANK_TRANSFER,
        CASH
    }

    public enum PaymentStatus {
        PENDING,
        COMPLETED,
        FAILED,
        REFUNDED
    }

    final UUID paymentId;
    final Booking booking;
    BigDecimal amount;
    PaymentType paymentType;
    PaymentStatus paymentStatus;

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
