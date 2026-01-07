package cli;

import users.User;

public class Session {
    
    private User currentUser;

    public boolean isLoggedIn(){
        return currentUser != null;
    }
    public void logIn(User user){
        currentUser = user;
    }
    public void logOut(){
        currentUser = null;
    }
    public User getUser(){
        return currentUser;
    }
}
