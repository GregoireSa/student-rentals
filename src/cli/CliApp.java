package cli;

import app.AppContext;

public class CliApp {
    // decides what menu to show until the program exits

    private final AppContext context;
    private final ConsoleHelper io;
    private final Session session;
    private boolean running = true;

    public CliApp(AppContext ctx){
        context = ctx;
        io = new ConsoleHelper();
        session = new Session();
    }

    public void run(){

        while (running){

            System.out.println("Welcome to Student Rentals!");

        }

    }
}
