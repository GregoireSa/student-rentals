package cli.menu;

import app.AppContext;
import cli.ConsoleHelper;
import cli.Session;
import java.util.ArrayList;
import system.DateRange;
import system.Listing;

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

    public void browseListings(){
        
        ArrayList<Listing> listings = context.listings().getAllListings();
        
        // handle no listings
        if (listings.isEmpty()){
            io.printError("No listings available.");
            return;
        }

        io.next();
        io.title("Available Listings");
        io.text("ID - City - £/week - No Occupants - status");
        
        for (int i = 0; i < listings.size(); i++){
            Listing l = listings.get(i);
            io.text(
                "(" + (i + 1) + ") " +
                l.getListingId() + " | " +
                l.getAddress().getCity() + " | " +
                "£" + l.getPricePerWeek() + " | " +
                l.getMaxOccupants() + " | " +
                l.getStatusString()
            );
        }
        io.text("");
        io.text("(n) view listing 'n'");
        io.text("(0) return to menu");
        int choice = io.readInt("Choose option");
        
        if (choice == 0){} // returns to .show() method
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
        io.title(listing.getAddress().getCity() + "Listing" +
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
            case 1 -> createRequest();
            case 0 -> {} // returns to .show() method

            default -> io.printError("Invalid option.");
        }
        
    }

    public void createRequest(){

    }

    public void viewRequests(){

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
