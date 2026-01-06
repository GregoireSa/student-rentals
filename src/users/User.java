package users;
import java.util.UUID;

public class User {

    public enum UserStatus{
        ACTIVE,
        SUSPENDED
    }

    private final UUID id;
    private String name;
    private String email;
    private String phone;
    private UserStatus status;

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
    public void setName(String newName){
        name = newName;
    }
    public void setEmail(String newEmail){
        email = newEmail;
    }
    public void setPhone(String newPhone){
        phone = newPhone;
    }
}
