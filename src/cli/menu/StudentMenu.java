package cli.menu;

import app.AppContext;
import cli.ConsoleHelper;
import cli.Session;
import java.time.LocalDate;
import java.util.ArrayList;
import system.BookingRequest;
import system.DateRange;
import system.Listing;
import users.Student;
import users.User;

public class StudentMenu {
        
    private final AppContext context;
    private final ConsoleHelper io;
    private final Session session;

    public StudentMenu(AppContext ctx, ConsoleHelper helper, Session appSession){
        context = ctx;
        io = helper;
        session = appSession;
    }

    public void show(){
        io.next();
        io.title("Student Menu");
        io.text("(1) Browse Listings");
        io.text("(2) My bookings requests");
        io.text("(0) Log out");

        int choice = io.readInt("Choose option");

        try{
            switch(choice){
                case 1 -> browseListings();
                case 2 -> viewRequests();
                case 0 -> logOut();
                default -> io.printError("Invalid input.");
            }
        }
        catch (IllegalArgumentException | IllegalStateException e){
            io.printError(e.getMessage());
        }
    }

    public Student validateStudent(){
        User currentUser = session.getUser();
        if (!(currentUser instanceof Student)){
            session.logOut();
            throw new IllegalStateException("You are not a student. Logged out.");
        }
        return (Student) currentUser;
    }

    public void browseListings(){
        
        ArrayList<Listing> listings = context.listings().getAllListings();
        
        // handle no listings
        if (listings.isEmpty()){
            io.printError("No listings available.");
            return;
        }

        io.next();
        io.title("Available Listings");
        io.text("City - £/week - No Occupants - status");
        
        for (int i = 0; i < listings.size(); i++){
            Listing l = listings.get(i);
            io.text("(" + (i + 1) + ") " + l.toString());
        }
        io.text("");
        io.text("(n) view listing 'n'");
        io.text("(0) return to menu");
        int choice = io.readInt("Choose option");
        
        if (choice == 0) return;
        else if (choice > 0 && choice <= listings.size()){
            Listing selectedListing = listings.get(choice - 1);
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
        io.text("Owner: " + listing.getOwner());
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
        io.text("(1) make a booking for this listing");
        io.text("(0) return to menu");
        int choice = io.readInt("Choose option");

        switch (choice){
            case 1 -> createRequest(listing);
            case 0 -> {return;}

            default -> io.printError("Invalid option.");
        }
        
    }

    public void createRequest(Listing listing){

        io.next();
        io.title("Request Booking - " + listing.getAddress().getCity());
        
        Student student = validateStudent();

        // get stay duration (dates)
        LocalDate startDate;
        LocalDate endDate;

        if (listing.getAvailability().isEmpty()){
            throw new IllegalStateException("Listing has no availability set.");
        }

        DateRange listingAvailability = listing.getAvailability().get(0);
        LocalDate listingStart = listingAvailability.getStart();
        LocalDate listingEnd = listingAvailability.getEnd();

        while (true){
            startDate = io.readDate("Start of stay");
            endDate = io.readDate("End of stay");

            if (endDate.isBefore(startDate)){
                io.printError("End date must be after the start date.");
                continue;
            }
            if (startDate.isBefore(listingStart)){
                io.printError("Start of stay must be after the listing's start date.");
                continue;
            }
            if (endDate.isAfter(listingEnd)){
                io.printError("End of stay must be before the listing's end date.");
                continue;
            }
            break;
        }
        DateRange stay = new DateRange(startDate, endDate);
        
        int maxOccupants = listing.getMaxOccupants();
        int occupants = io.readInt("Number of occupants (maximum " + maxOccupants + ")");

        BookingRequest request = context.bookings().requestBooking(student, listing, stay, occupants);
        io.text("Booking request successfully created. Status: " + request.getStatus().toString().toLowerCase());
        viewRequest(request);

    }

    public void viewRequests(){

        Student student = validateStudent();

        ArrayList<BookingRequest> myRequests = context.bookings().getStudentRequests(student);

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

        // can cancel if request is still pending
        if (request.getStatus().equals(BookingRequest.BookingRequestStatus.PENDING)){
            io.text("(1) cancel request");
            io.text("(0) return to menu");
            
            int choice = io.readInt("Choose option");
            switch (choice){
                case 1 -> {
                    context.bookings().cancelBookingRequest(request);
                    io.text("Request successfully cancelled.");
                    io.readLine("Press enter to return to menu.");
                }
                case 0 -> {return;}
                default -> io.printError("Invalid input.");
            }
        }
        else{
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
