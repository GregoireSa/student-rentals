package system;
import java.util.UUID;
import users.Student;

public class BookingRequest {
    
    public enum BookingRequestStatus {
        PENDING,
        APPROVED,
        REJECTED
    }

    private final UUID requestId;
    private final Student student;
    private final Listing listing;
    private DateRange stay;
    private int occupants;
    private BookingRequestStatus requestStatus;

    public BookingRequest(Student rStudent, Listing rListing,
        DateRange rStay, int rOccupants, BookingRequestStatus status){
            
            requestId = UUID.randomUUID();
            student = rStudent;
            listing = rListing;
            stay = rStay;
            occupants = rOccupants;
            requestStatus = status;
        }

    public UUID getRequestId(){
        return requestId;
    }
    public Student getStudent(){
        return student;
    }
    public Listing getListing(){
        return listing;
    }
    public DateRange getStay(){
        return stay;
    }
    public int getOccupants(){
        return occupants;
    }
    public BookingRequestStatus getStatus(){
        return requestStatus;
    }

    public void reject(){
        requestStatus = BookingRequestStatus.REJECTED;
    }
    public void approve(){
        requestStatus = BookingRequestStatus.APPROVED;
    }
    public void setStay(DateRange newStay){
        stay = newStay;
    }
    public void setOccupants(int newOccupants){
        occupants = newOccupants;
    }
}
