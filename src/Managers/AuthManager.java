package managers;

import storage.UserStorage;
import users.HomeOwner;
import users.Student;

public class AuthManager {
    
    private final UserStorage userStorage;

    public AuthManager(UserStorage storage){
        userStorage = storage;
    }

    private void validateFields(String name, String email, String phone){
        
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be null/blank.");
        }
        if (phone == null || phone.isBlank()){
            throw new IllegalArgumentException("Phone cannot be null/blank.");
        }
        if (email == null || email.isBlank()){
            throw new IllegalArgumentException("Email cannot be null/blank.");
        }
        if (!email.contains("@")){
            throw new IllegalArgumentException("Email must contain '@'.");
        }
        if (userStorage.emailExists(email)){
            throw new IllegalStateException("Email already exists.");
        }

    }

    public void validateUniversity(String university){
        
        if (university == null || university.isBlank()){
            throw new IllegalArgumentException("University cannot be null/blank.");
        }
    }

    public void validatePaymentMethod(HomeOwner.PaymentMethod paymentMethod){
        
        if (paymentMethod == null){
            throw new IllegalArgumentException("Payment method cannot be null/blank.");
        }
    }

    public Student registerStudent(
        String name,
        String email,
        String phone,
        String university
    ){
        validateFields(name, email, phone);
        validateUniversity(university);

        Student newStudent = new Student(name,email, phone, university);
        userStorage.addStudent(newStudent);
        return newStudent;
    }

    public HomeOwner registerOwner(
        String name,
        String email,
        String phone,
        HomeOwner.PaymentMethod paymentMethod
    ){
        validateFields(name, email, phone);
        validatePaymentMethod(paymentMethod);

        HomeOwner newOwner = new HomeOwner(name, email, phone, paymentMethod);
        userStorage.addHomeOwner(newOwner);
        return newOwner;
    }
}