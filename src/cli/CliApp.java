package cli;

import app.AppContext;
import cli.menu.OwnerMenu;
import cli.menu.StudentMenu;
import cli.menu.WelcomeMenu;
import users.Student;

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

    public void stop(){
        running = false;
    }

    public void run(){

        while (running){

            if (!session.isLoggedIn()){
                new WelcomeMenu(context, io, session, this).show();
            }
            else if (session.getUser() instanceof Student){
                new StudentMenu(context, io, session).show();
            }
            else {
                new OwnerMenu(context, io, session).show();
            }
        }
    }
}
