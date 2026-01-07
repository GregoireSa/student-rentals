package managers;

import java.math.BigDecimal;
import java.util.ArrayList;
import storage.ListingStorage;
import system.Address;
import system.DateRange;
import system.Listing;
import system.Listing.RoomType;
import users.HomeOwner;

public class ListingManager {
    
    private final ListingStorage listingStorage;

    public ListingManager(ListingStorage storage){
        listingStorage = storage;
    }

    private void validateFields(HomeOwner owner, Address address, RoomType roomType,
        int maxOccupants, BigDecimal pricePerWeek, BigDecimal deposit,
        ArrayList<DateRange> availability, Listing.ListingStatus status){

            if (owner == null || address == null || roomType == null || pricePerWeek == null ||
                deposit == null || availability == null || status == null){
                    throw new IllegalArgumentException("Field cannot be null.");
                }
            if (maxOccupants <= 0){
                throw new IllegalArgumentException("Occupants must be greater than 0.");
            }
            // signum returns -1 if -ve, 1 if +ve, and 0 if zero
            if (pricePerWeek.signum() <= 0){
                throw new IllegalArgumentException("Price must be greater than 0.");
            }
            if (deposit.signum() <= 0){
                throw new IllegalArgumentException("Deposit must be greater than 0.");
            }
            if (deposit.compareTo(pricePerWeek) >= 0){
                throw new IllegalArgumentException("Deposit must be less than the price.");
            }

            for (DateRange d : availability){
                if (d == null){
                    throw new IllegalArgumentException("No date ranges in availability can be null.");
                }
            }
        }

    public Listing addListing(HomeOwner owner, Address address, RoomType roomType,
        int maxOccupants, BigDecimal pricePerWeek, BigDecimal deposit,
        ArrayList<DateRange> availability, Listing.ListingStatus status){
        
            validateFields(owner, address, roomType, maxOccupants, pricePerWeek,
                deposit, availability, status);

            Listing newListing = new Listing(owner, address, roomType, maxOccupants,
                pricePerWeek, deposit, availability, status);
            
            listingStorage.addListing(newListing);
            return newListing;
    }

    public ArrayList<Listing> findListingsByOwner(HomeOwner owner){
        
        ArrayList<Listing> ownerListings = new ArrayList<>();
        
        for (Listing l : listingStorage.getListings()){
            if (l.getOwner().equals(owner)){
                ownerListings.add(l);
            }
        }
        return ownerListings;
    }

    public ArrayList<Listing> getAllListings(){
        return listingStorage.getListings();
    }
}
