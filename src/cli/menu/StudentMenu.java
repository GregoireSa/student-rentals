package cli.menu;

import app.AppContext;
import cli.ConsoleHelper;
import cli.Session;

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
        io.text("(1) View Listings");
        io.text("(2) My bookings requests");
        io.text("(0) Log out");

        int choice = io.readInt("Choose option");

        try{
            switch(choice){
                case 1 -> viewListings();
                case 2 -> viewRequests();
                case 0 -> logOut();
                default -> io.printError("Invalid input.");
            }
        }
        catch (IllegalArgumentException | IllegalStateException e){
            io.printError(e.getMessage());
        }
    }

    public void viewListings(){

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
