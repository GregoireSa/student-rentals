package storage;

import java.util.ArrayList;
import java.util.UUID;
import system.Listing;

public class ListingStorage {
    
    private final ArrayList<Listing> listings = new ArrayList<>();

    public Listing findBooking(UUID listingId){
        
        for (Listing l : listings){
            if (l.getListingId().equals(listingId)){
                return l;
            }
        }
        return null;
    }

    public void addBooking(Listing newListing){
        listings.add(newListing);
    }
}
