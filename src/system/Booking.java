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

    private final UUID bookingId;
    private final BookingRequest request;
    private final Listing listing;
    private final Student student;
    private DateRange stay;
    private BigDecimal agreedPrice;
    private BigDecimal depositHeld;
    private BookingStatus status;

    public Booking(BookingRequest bRequest, Listing bListing, Student bStudent,
        DateRange bStay, BigDecimal price, BigDecimal deposit){

            bookingId = UUID.randomUUID();
            request = bRequest;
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
    public BookingRequest getRequest(){
        return request;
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
    public void setStay(DateRange newStay){
        stay = newStay;
    }
    public void setPrice(BigDecimal newPrice){
        agreedPrice = newPrice;
    }
    public void setDeposit(BigDecimal newDeposit){
        depositHeld = newDeposit;
    }

}