package system;
import java.math.BigDecimal;
import java.util.UUID;


public class Booking {
    
    public enum BookingStatus {
        AWAITING_PAYMENT,
        PAID,
        REFUNDED,
        CANCELLED
    }

    UUID bookingId;
    UUID requestId;
    UUID listingId;
    UUID studentId;
    DateRange stay;
    BigDecimal agreedPrice;
    BigDecimal depositHeld;
    BookingStatus status;

    public Booking(UUID bRequestId, UUID bListingId, UUID bStudentId,
        DateRange bStay, BigDecimal price, BigDecimal deposit){

            bookingId = UUID.randomUUID();
            requestId = bRequestId;
            listingId = bListingId;
            studentId = bStudentId;
            stay = bStay;
            agreedPrice = price;
            depositHeld = deposit;
            status = BookingStatus.AWAITING_PAYMENT;
    }

    public UUID getBookingId(){
        return bookingId;
    }

    public BookingStatus getBookingStatus(){
        return status;
    }

    public DateRange getStay(){
        return stay;
    }

    public void refund(){
        if (status == BookingStatus.PAID){
            status = BookingStatus.REFUNDED;
        }
    }

    public void pay(){
        if (status == BookingStatus.AWAITING_PAYMENT){
            status = BookingStatus.PAID;
        }
    }

    public void cancel(){
        if (status == BookingStatus.AWAITING_PAYMENT || status == BookingStatus.REFUNDED){
            status = BookingStatus.CANCELLED;
        }
    }

}