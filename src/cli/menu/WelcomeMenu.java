package cli.menu;

import app.AppContext;
import cli.CliApp;
import cli.ConsoleHelper;
import cli.Session;
import users.HomeOwner;
import users.User;

public class WelcomeMenu {
    
    private final AppContext context;
    private final ConsoleHelper io;
    private final Session session;
    private final CliApp app;

    public WelcomeMenu(AppContext ctx, ConsoleHelper helper, Session appSession, CliApp cliApp){
        context = ctx;
        io = helper;
        session = appSession;
        app = cliApp;
    }

    public void show(){
        io.next();
        io.title("Welcome Menu");
        io.text("(1) Log In");
        io.text("(2) Register");
        io.text("(0) Exit Program");
        io.text("");

        int choice = io.readInt("Choose option");

        try{
            switch(choice){
                case 1 -> logIn();
                case 2 -> register();
                case 0 -> exit();
                default -> io.printError("Invalid option.");
            }
        }
        // catch any errors thrown by managers
        catch (IllegalArgumentException | IllegalStateException e){
            io.printError(e.getMessage());
        }
    }

    public void logIn(){
        
        io.next();
        io.title("Log In");

        String email = io.readLine("Email");
        
        User user = context.auth().loginByEmail(email);
        session.logIn(user);
        io.text("Logged in successfully.");
    }

    public void register(){

        io.next();
        io.title("Register");
        io.text("(1) Student");
        io.text("(2) Home Owner");

        int choice = io.readInt("Choose option");

        switch(choice){
            case 1 -> registerStudent();
            case 2 -> registerOwner();
            default -> io.printError("Invalid option.");
        }
    }

    public void registerStudent(){

        String name = io.readLine("Name");
        String email = io.readLine("Email");
        String phone = io.readLine("Phone");
        String university = io.readLine("University");

        User user = context.auth().registerStudent(name, email, phone, university);
        // login after registration
        session.logIn(user);
        io.text("Successfully registered. Logged in.");
    }

    public void registerOwner(){

        String name = io.readLine("Name");
        String email = io.readLine("Email");
        String phone = io.readLine("Phone");
        io.text("Payment Method:");
        io.text("(1) card");
        io.text("(2) bank transfer");
        io.text("(3) paypal");
        int method = io.readInt("Choose option");

        HomeOwner.PaymentMethod paymentMethod;

        switch (method){
            case 1 -> paymentMethod = HomeOwner.PaymentMethod.CARD;
            case 2 -> paymentMethod = HomeOwner.PaymentMethod.BANK_TRANSFER;
            case 3 -> paymentMethod = HomeOwner.PaymentMethod.PAYPAL;
            default -> throw new IllegalArgumentException("Invalid payment method.");
        }

        User user = context.auth().registerOwner(name, email, phone, paymentMethod);
        // login after registration
        session.logIn(user);
        io.text("Successfully registered. Logged in.");
    }

    public void exit(){
        app.stop();
    }

}
