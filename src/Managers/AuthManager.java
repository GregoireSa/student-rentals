package managers;

import storage.UserStorage;
import users.HomeOwner;
import users.Student;
import users.User;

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
        if (userStorage.findStudentByEmail(email) != null ||
            userStorage.findOwnerByEmail(email) != null){
            throw new IllegalStateException("Email already exists.");
        }

    }

    private void validateUniversity(String university){
        
        if (university == null || university.isBlank()){
            throw new IllegalArgumentException("University cannot be null/blank.");
        }
    }

    private void validatePaymentMethod(HomeOwner.PaymentMethod paymentMethod){
        
        if (paymentMethod == null){
            throw new IllegalArgumentException("Payment method cannot be null.");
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

    public User loginByEmail(String email){

        if (email == null || email.isBlank()){
            throw new IllegalArgumentException("Email cannot be null/blank.");
        }

        Student s = userStorage.findStudentByEmail(email);
        if (s != null){
            if (!s.isActive()){
                throw new IllegalStateException("User is suspended.");
            }
            return s;
        }

        HomeOwner o = userStorage.findOwnerByEmail(email);
        if (o != null){
            if (!o.isActive()){
                throw new IllegalStateException("User is suspended.");
            }
            return o;
        }
        
        throw new IllegalArgumentException("No account linked to the email."); 
    }
}