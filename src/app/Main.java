package app;

import cli.CliApp;
import managers.AuthManager;
import managers.BookingManager;
import managers.ListingManager;
import storage.BookingStorage;
import storage.ListingStorage;
import storage.RequestStorage;
import storage.UserStorage;

public class Main {
    
    public static void main(String[] args){

        // storages
        UserStorage userStorage = new UserStorage();
        RequestStorage requestStorage = new RequestStorage();
        BookingStorage bookingStorage = new BookingStorage();
        ListingStorage listingStorage = new ListingStorage();

        // managers
        AuthManager authManager = new AuthManager(userStorage);
        BookingManager bookingManager = new BookingManager(requestStorage, bookingStorage);
        ListingManager listingManager = new ListingManager(listingStorage);

        // context
        AppContext context = new AppContext(
            authManager,
            bookingManager,
            listingManager
        );

        // start CLI
        CliApp app = new CliApp(context);
        app.run();

    }
}
