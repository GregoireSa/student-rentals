package system;
import java.math.BigDecimal;
import java.util.UUID;
import users.Student;


public class Booking {
    
    public enum BookingStatus {
        AWAITING_PAYMENT,
        DEPOSIT_PAID,
        RENT_PAID,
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

    public Booking(BookingRequest bRequest, BigDecimal price, BigDecimal deposit){

            bookingId = UUID.randomUUID();
            request = bRequest;
            listing = request.getListing();
            student = request.getStudent();
            stay = request.getStay();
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
        if (status == BookingStatus.RENT_PAID){
            status = BookingStatus.REFUNDED;
        }
    }
    public void pay_deposit(){
        if (status == BookingStatus.AWAITING_PAYMENT){
            status = BookingStatus.DEPOSIT_PAID;
        }
    }
    public void pay_rent(){
        if (status == BookingStatus.AWAITING_PAYMENT ||
            status == BookingStatus.DEPOSIT_PAID){
            status = BookingStatus.RENT_PAID;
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