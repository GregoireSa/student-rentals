package cli.menu;

import app.AppContext;
import cli.ConsoleHelper;
import cli.Session;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import system.Address;
import system.BookingRequest;
import system.DateRange;
import system.Listing;
import users.HomeOwner;
import users.User;

public class OwnerMenu {
        
    private final AppContext context;
    private final ConsoleHelper io;
    private final Session session;

    public OwnerMenu(AppContext ctx, ConsoleHelper helper, Session appSession){
        context = ctx;
        io = helper;
        session = appSession;
    }
    
    public void show(){
        io.next();
        io.title("Owner Menu");
        io.text("(1) Create listing");
        io.text("(2) My listings");
        io.text("(3) View booking requests");
        io.text("(0) Log out");

        int choice = io.readInt("Choose option");

        try{
            switch(choice){
                case 1 -> createListing();
                case 2 -> viewMyListings();
                case 3 -> viewRequests();
                case 0 -> logOut();
                default -> io.printError("Invalid input.");
            }
        }
        catch (IllegalArgumentException | IllegalStateException e){
            io.printError(e.getMessage());
        }
    }

    private HomeOwner validateOwner(){
        User currentUser = session.getUser();
        if (!(currentUser instanceof HomeOwner)){
            session.logOut();
            throw new IllegalStateException("You are not an owner. Logged out.");
        }
        return (HomeOwner) currentUser;
    }

    public void createListing(){

        io.next();
        io.title("Create a new listing");

        HomeOwner owner = validateOwner();

        // get address
        String streetName = io.readLine("Street name");
        int houseNumber = io.readInt("House number");
        String postcode = io.readLine("Postcode");
        String city = io.readLine("City");
        Address address = new Address(streetName, houseNumber, postcode, city);

        // get room type
        io.text("Room type:");
        io.text("(1) en-suite");
        io.text("(2) shared");
        io.text("(3) studio");
        int type = io.readInt("Choose option");

        Listing.RoomType roomType;

        switch (type){
            case 1 -> roomType = Listing.RoomType.ENSUITE;
            case 2 -> roomType = Listing.RoomType.SHARED;
            case 3 -> roomType = Listing.RoomType.STUDIO;
            default -> throw new IllegalArgumentException("Invalid room type.");
        }

        // get other fields
        int maxOccupants = io.readInt("Max. occupants");
        BigDecimal pricePerWeek = io.readCurrency("£/week");
        BigDecimal deposit = io.readCurrency("Deposit amount");

        // get date range
        LocalDate startDate;
        LocalDate endDate;

        while (true){

            startDate = io.readDate("Available from");
            endDate = io.readDate("Available until");
            
            if (endDate.isBefore(startDate)){
                io.printError("End date must be after the start date.");
                continue;
            }
            break;
        }

        DateRange dateRange = new DateRange(startDate, endDate);
        ArrayList<DateRange> availability = new ArrayList<>();
        availability.add(dateRange);

        Listing newListing = context.listings().addListing(owner, address, roomType, maxOccupants,
                                                    pricePerWeek, deposit, availability);
        
        io.text("\nSuccessfully created listing.");

        viewListing(newListing);
    }

    public void viewMyListings(){

        HomeOwner owner = validateOwner();
        ArrayList<Listing> myListings = context.listings().findListingsByOwner(owner);

        if (myListings.isEmpty()){
            io.printError("You have no listings yet.");
            return;
        }

        io.next();
        io.title("My Listings");
        io.text("City - £/week - No Occupants - status");
        
        for (int i = 0; i < myListings.size(); i++){
            Listing l = myListings.get(i);
            io.text("(" + (i + 1) + ") " + l.toString());
        }

        io.text("");
        io.text("(n) view listing 'n'");
        io.text("(0) return to menu");
        int choice = io.readInt("Choose option");

        if (choice == 0) return;
        else if (choice > 0 && choice <= myListings.size()){
            Listing selectedListing = myListings.get(choice - 1);
            viewListing(selectedListing);
        }
        else {
            io.printError("Invalid choice.");
        }
    }

    public void viewListing(Listing listing){

        io.next();
        io.title(listing.getAddress().getCity() + " Listing" +
        " [" + listing.getStatusString() + "]");
        io.text("ID: " + listing.getListingId());
        io.text("Owner: " + listing.getOwner().getName());
        io.text("Address: " + listing.getAddress().toString());
        io.text("Room type: " + listing.getRoomTypeString());
        io.text("Max. occupants: " + listing.getMaxOccupants());
        io.text("£/week: £" + listing.getPricePerWeek());
        io.text("Deposit amount: £" + listing.getDeposit());
        io.text("");
        io.text("Availability: ");
        for (DateRange dRange : listing.getAvailability()){
            io.text(dRange.getStart() + " - " + dRange.getEnd());
        }
        io.text("");
        io.text("Press enter to return to menu.");
        io.readLine("");
    }

    public void viewRequests(){

        HomeOwner owner = validateOwner();
        
        ArrayList<BookingRequest> myRequests = context.bookings().getOwnerRequests(owner);

        if (myRequests.isEmpty()){
            io.printError("You don't have any requests yet.");
            return;
        }

        io.next();
        io.title("My Requests");
        io.text("City - Stay - Number of Occupants - status");

        for (int i = 0; i < myRequests.size(); i++){
            BookingRequest r = myRequests.get(i);
            io.text("(" + (i + 1) + ") " + r.toString());
        }

        io.text("");
        io.text("(n) view request 'n'");
        io.text("(0) return to menu");
        int choice = io.readInt("Choose option");
        
        if (choice == 0) return;
        else if (choice > 0 && choice <= myRequests.size()){
            BookingRequest selectedRequest = myRequests.get(choice - 1);
            viewRequest(selectedRequest);
        }
        else {
            io.printError("Invalid choice.");
        }
    }

    public void viewRequest(BookingRequest request){

        io.next();
        // show "{city name} request [{status}]"
        io.title(request.getListing().getAddress().getCity() + " Request" +
        " [" + request.getStatus().toString().toLowerCase() + "]");
        io.text("ID: " + request.getRequestId());
        io.text("Student: " + request.getStudent().getName());
        io.text("Owner: " + request.getListing().getOwner().getName());
        io.text("Address: " + request.getListing().getAddress().toString());
        io.text("Stay: " + request.getStay().getStart() + " - " + request.getStay().getEnd());
        io.text("Number of occupants: " + request.getOccupants() + " people");
        io.text("");

        // allow status changes if request is pending
        if (request.getStatus().equals(BookingRequest.BookingRequestStatus.PENDING)){
            io.text("(1) approve request");
            io.text("(2) reject request");
            io.text("(0) return to menu");
            
            Listing listing = request.getListing();
            HomeOwner owner = validateOwner();
            BigDecimal price = listing.getPricePerWeek();
            BigDecimal deposit = listing.getDeposit();

            int choice = io.readInt("Choose option");
            switch (choice){
                case 1 -> {
                    context.bookings().approveBookingRequest(request, owner, price, deposit);
                    io.text("Booking successfully approved.");
                    io.readLine("Press enter to return to menu.");
                }
                case 2 -> {
                    context.bookings().rejectBookingRequest(request);
                    io.text("Booking successfully rejected.");
                    io.readLine("Press enter to return to menu.");
                }
                case 0 -> {return;}
                default -> io.printError("Invalid input.");
            }
        }
        else {
            io.readLine("Press enter to return to menu.");
        }
    }

    public void logOut(){
        io.next();
        String confirm = io.readLine("Are you sure you want to log out? (y/n)");
        confirm = confirm.toLowerCase();
        
        switch (confirm){
            case "y", "yes" -> session.logOut();
            // anything but yes should cancel
        }
    }
}
