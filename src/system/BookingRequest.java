package system;
import java.util.UUID;
import users.Student;

public class BookingRequest {
    
    public enum BookingRequestStatus {
        PENDING,
        APPROVED,
        REJECTED,
        CANCELLED
    }

    private final UUID requestId;
    private final Student student;
    private final Listing listing;
    private DateRange stay;
    private int occupants;
    private BookingRequestStatus requestStatus;

    public BookingRequest(Student rStudent, Listing rListing,
        DateRange rStay, int rOccupants){
            
            requestId = UUID.randomUUID();
            student = rStudent;
            listing = rListing;
            stay = rStay;
            occupants = rOccupants;
            requestStatus = BookingRequestStatus.PENDING;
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
    public void cancel(){
        requestStatus = BookingRequestStatus.CANCELLED;
    }
    public void setStay(DateRange newStay){
        stay = newStay;
    }
    public void setOccupants(int newOccupants){
        occupants = newOccupants;
    }

    @Override
    public String toString(){
        return listing.getAddress().getCity() + " | " +
        stay.getStart() + " - " + stay.getEnd() + " | " +
        occupants + " people" + " | " +
        "[" + requestStatus.toString().toLowerCase() + "]";
    }
}
