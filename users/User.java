package users;
import java.util.UUID;

public class User {

    enum UserStatus{
        ACTIVE,
        SUSPENDED
    }

    UUID id;
    String name;
    String email;
    String phone;
    UserStatus status;

    public User (String uName, String uEmail, String uPhone) {
        id = UUID.randomUUID();
        name = uName;
        email = uEmail;
        phone = uPhone;
        status = UserStatus.ACTIVE;
    }

    public UUID getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getPhone(){
        return phone;
    }
    public boolean isActive(){
        return status == UserStatus.ACTIVE;
    }
    public void suspend(){
        status = UserStatus.SUSPENDED;
    }
    public void reactivate(){
        status = UserStatus.ACTIVE;
    }
}
