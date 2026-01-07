package storage;

import java.util.ArrayList;
import java.util.UUID;
import system.Listing;

public class ListingStorage {
    
    private final ArrayList<Listing> listings = new ArrayList<>();

    public Listing findListing(UUID listingId){
        
        for (Listing l : listings){
            if (l.getListingId().equals(listingId)){
                return l;
            }
        }
        return null;
    }

    public void addListing(Listing newListing){
        listings.add(newListing);
    }

    public ArrayList<Listing> getListings(){
        return listings;
    }
}
