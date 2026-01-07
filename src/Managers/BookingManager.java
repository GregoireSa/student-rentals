package managers;

import java.math.BigDecimal;
import java.util.ArrayList;
import storage.BookingStorage;
import storage.RequestStorage;
import system.Booking;
import system.BookingRequest;
import system.DateRange;
import system.Listing;
import users.HomeOwner;
import users.Student;

public class BookingManager {
    
    private final RequestStorage requestStorage;
    private final BookingStorage bookingStorage;

    public BookingManager(RequestStorage reqStorage, BookingStorage bookStorage){
        requestStorage = reqStorage;
        bookingStorage = bookStorage;
    }

    private void validateRequestFields(Student student, Listing listing, DateRange stay){
        if (student == null || listing == null || stay == null){
            throw new IllegalArgumentException("Fields cannot be null.");
        }
    }

    private void validateBookingFields(BigDecimal price, BigDecimal deposit){
        if (price == null || deposit == null){
            throw new IllegalArgumentException("Fields cannot be null.");
        }
        // signum returns -1 if -ve, 1 if +ve, and 0 if zero
        if (price.signum() <= 0){
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
        if (deposit.signum() <= 0){
            throw new IllegalArgumentException("Deposit must be greater than 0.");
        }
        if (deposit.compareTo(price) > 0){
            throw new IllegalArgumentException("Deposit must be less than the price.");
        }
    }

    public BookingRequest requestBooking(Student student, Listing listing, DateRange stay,
        int occupants){

        // ensure that the listing is still available
        if (listing.getStatus().equals(Listing.ListingStatus.UNAVAILABLE)){
            throw new IllegalStateException("This listing is not currently available.");
        }

        validateRequestFields(student, listing, stay);
        BookingRequest newRequest = new BookingRequest(student, listing, stay, occupants);
        requestStorage.addRequest(newRequest);
        listing.setUnavailable();
        return newRequest;
    }

    public Booking approveBookingRequest(BookingRequest request, HomeOwner approvingOwner,
        BigDecimal price, BigDecimal deposit){
        
        validateBookingFields(price, deposit);

        // reject if homeowner does not own the listing
        Listing listing = request.getListing();
        HomeOwner listingOwner = listing.getOwner();
        if (!listingOwner.equals(approvingOwner)){
            throw new IllegalStateException("Owner does not own this listing.");
        }

        if (request.getStatus() != BookingRequest.BookingRequestStatus.PENDING){
            throw new IllegalStateException("Request is not pending so it cannot be approved.");
        }

        request.approve();

        Booking newBooking = new Booking(
            request,
            price,
            deposit);
        
        bookingStorage.addBooking(newBooking);
        return newBooking;
    }

    public void rejectBookingRequest(BookingRequest request){
        if (request.getStatus() == BookingRequest.BookingRequestStatus.PENDING) {request.reject();}
    }

    public void cancelBookingRequest(BookingRequest request){
        if (request.getStatus() == BookingRequest.BookingRequestStatus.PENDING) {request.cancel();}
    }

    public ArrayList<BookingRequest> getStudentRequests(Student student){
        
        ArrayList<BookingRequest> requests = requestStorage.getRequests();
        ArrayList<BookingRequest> studentRequests = new ArrayList<>();

        for (BookingRequest r : requests){
            if (r.getStudent().equals(student)){
                studentRequests.add(r);
            }
        }
        return studentRequests;
    }

    public ArrayList<BookingRequest> getOwnerRequests(HomeOwner owner){

        ArrayList<BookingRequest> requests = requestStorage.getRequests();
        ArrayList<BookingRequest> ownerRequests = new ArrayList<>();

        for (BookingRequest r : requests){
            if (r.getListing().getOwner().equals(owner)){
                ownerRequests.add(r);
            }
        }
        return ownerRequests;
    }

}