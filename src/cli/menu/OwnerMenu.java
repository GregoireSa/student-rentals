package cli.menu;

import app.AppContext;
import cli.ConsoleHelper;
import cli.Session;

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
