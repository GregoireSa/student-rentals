package system;
import java.math.BigDecimal;
import java.util.UUID;
import users.Student;


public class Booking {
    
    public enum BookingStatus {
        AWAITING_PAYMENT,
        PAID,
        REFUNDED,
        CANCELLED
    }

    final UUID bookingId;
    final UUID requestId;
    final Listing listing;
    final Student student;
    DateRange stay;
    BigDecimal agreedPrice;
    BigDecimal depositHeld;
    BookingStatus status;

    public Booking(UUID bRequestId, Listing bListing, Student bStudent,
        DateRange bStay, BigDecimal price, BigDecimal deposit){

            bookingId = UUID.randomUUID();
            requestId = bRequestId;
            listing = bListing;
            student = bStudent;
            stay = bStay;
            agreedPrice = price;
            depositHeld = deposit;
            status = BookingStatus.AWAITING_PAYMENT;
    }

    public UUID getBookingId(){
        return bookingId;
    }

    public UUID getRequestId(){
        return requestId;
    }

    public Listing getListing(){
        return listing;
    }

    public Student getStudent(){
        return student;
    }

    public BigDecimal getPrice(){
        return agreedPrice;
    }

    public BigDecimal getDeposit(){
        return depositHeld;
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