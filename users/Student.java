package users;
import java.util.UUID;

public class Student extends User {

    UUID studentId;
    String university;
    boolean verified;

    public Student(String name, String email, String phone, String stUniversity) {
        super(name, email, phone);
        studentId = UUID.randomUUID();
        university = stUniversity;
        verified = false;
    }
    
    UUID getStudentId(){
        return studentId;
    }
    String getUniversity(){
        return university;
    }
    boolean isVerified(){
        return verified;
    }
    void setVerified(boolean newVerified){
        verified = newVerified;
    }
}