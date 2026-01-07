package cli.menu;

import app.AppContext;
import cli.ConsoleHelper;
import cli.Session;
import java.util.ArrayList;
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
        io.text("(3) View bookings requests");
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

    public void createListing(){

    }

    public void viewMyListings(){

        User currentUser = session.getUser();
        // ensure that the user is a home owner
        if (!(currentUser instanceof HomeOwner)){
            session.logOut();
            throw new IllegalStateException("You are not an owner. Logged out.");
        }
        HomeOwner owner = (HomeOwner) currentUser;
        ArrayList<Listing> myListings = context.listings().findListingsByOwner(owner);

        if (myListings.isEmpty()){
            io.printError("You have no listings yet.");
            return;
        }

        io.next();
        io.title("My Listings");
        io.text("ID - City - £/week - No Occupants - status");
        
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
        io.text("Press enter to return to menu.");
        io.readLine("");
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
