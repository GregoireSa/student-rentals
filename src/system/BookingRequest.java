package system;
import java.util.UUID;
import users.Student;

public class BookingRequest {
    
    public enum BookingRequestStatus {
        PENDING,
        APPROVED,
        REJECTED
    }

    final UUID requestId;
    final Student student;
    final Listing listing;
    DateRange stay;
    int occupants;
    BookingRequestStatus requestStatus;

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
}
