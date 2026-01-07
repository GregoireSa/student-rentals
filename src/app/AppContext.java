package app;

import managers.AuthManager;
import managers.BookingManager;
import managers.ListingManager;

public class AppContext {
    
    private final AuthManager authManager;
    private final BookingManager bookingManager;
    private final ListingManager listingManager;

    public AppContext(AuthManager auth, BookingManager booking, ListingManager listing){
        authManager = auth;
        bookingManager = booking;
        listingManager = listing;
    }

    public AuthManager auth(){
        return authManager;
    }
    public BookingManager bookings(){
        return bookingManager;
    }
    public ListingManager listings(){
        return listingManager;
    }
}
