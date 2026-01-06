package storage;

import java.util.ArrayList;
import java.util.UUID;
import system.Booking;

public class BookingStorage {
    
    private final ArrayList<Booking> bookings = new ArrayList<>();

    public Booking findBooking(UUID bookingId){
        
        for (Booking b : bookings){
            if (b.getBookingId().equals(bookingId)){
                return b;
            }
        }
        return null;
    }

    public void addBooking(Booking newBooking){
        bookings.add(newBooking);
    }
}
