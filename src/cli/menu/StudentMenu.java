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
        
    }
}
