package system;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;
import users.HomeOwner;

public class Listing {

    public enum RoomType {
        ENSUITE,
        SHARED,
        STUDIO
    }

    public enum ListingStatus {
        AVAILABLE,
        UNAVAILABLE
    }

    private final UUID listingId;
    private final HomeOwner owner;
    private Address address;
    private RoomType roomType;
    private int maxOccupants;
    private BigDecimal pricePerWeek;
    private BigDecimal deposit;
    private ArrayList<DateRange> availability;
    private ListingStatus status;

    public Listing(HomeOwner lOwner, Address lAddress, RoomType lRoomType,
        int lMaxOccupants, BigDecimal lPricePerWeek, BigDecimal lDeposit,
        ArrayList<DateRange> lAvailability, ListingStatus lStatus){

        listingId = UUID.randomUUID();
        owner = lOwner;
        address = lAddress;
        roomType = lRoomType;
        maxOccupants = lMaxOccupants;
        pricePerWeek = lPricePerWeek;
        deposit = lDeposit;
        availability = lAvailability;
        status = lStatus;
    }

    public UUID getListingId(){
        return listingId;
    }
    public HomeOwner getOwner(){
        return owner;
    }
    public Address getAddress(){
        return address;
    }
    public RoomType getRoomType(){
        return roomType;
    }
    public String getRoomTypeString(){
        return roomType.toString().toLowerCase();
    }
    public int getMaxOccupants(){
        return maxOccupants;
    }
    public BigDecimal getPricePerWeek(){
        return pricePerWeek;
    }
    public BigDecimal getDeposit(){
        return deposit;
    }
    public ArrayList<DateRange> getAvailability(){
        return availability;
    }
    public ListingStatus getStatus(){
        return status;
    }
    public String getStatusString(){
        return status.toString().toLowerCase();
    }
    
    public void setAvailable(){
        status = ListingStatus.AVAILABLE;
    }
    public void setUnavailable(){
        status = ListingStatus.UNAVAILABLE;
    }
    public void setAddress(Address newAddress){
        address = newAddress;
    }
    public void setMaxOccupants(int newMaxOccupants){
        maxOccupants = newMaxOccupants;
    }
    public void setPricePerWeek(BigDecimal newPricePerWeek){
        pricePerWeek = newPricePerWeek;
    }
    public void setDeposit(BigDecimal newDeposit){
        deposit = newDeposit;
    }
    public void setAvailability(ArrayList<DateRange> newAvailability){
        availability = newAvailability;
    }
    public void setRoomType(RoomType newRoomType){
        roomType = newRoomType;
    }

    @Override
    public String toString(){
        return getListingId() + " | " +
                getAddress().getCity() + " | " +
                "£" + getPricePerWeek() + " | " +
                getMaxOccupants() + " | " +
                getStatusString();
    }

}
