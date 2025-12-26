package users;
import java.util.UUID;

public class Student extends User {

    UUID studentId;
    String university;
    boolean verified;

    public Student(String name, String email, String phone, String sUniversity) {
        super(name, email, phone);
        studentId = UUID.randomUUID();
        university = sUniversity;
        verified = false;
    }
    
    public UUID getStudentId(){
        return studentId;
    }
    public String getUniversity(){
        return university;
    }
    public boolean isVerified(){
        return verified;
    }
    public void setVerified(boolean newVerified){
        verified = newVerified;
    }
}