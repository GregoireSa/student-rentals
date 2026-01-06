package storage;
import java.util.ArrayList;
import java.util.UUID;
import users.HomeOwner;
import users.Student;

public class UserStorage {
    
    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<HomeOwner> homeOwners = new ArrayList<>();

    public Student findStudent(UUID id){

        for (Student s: students){
            if (s.getId().equals(id)){
                return s;
            }
        }
        return null;
    }

    public HomeOwner findHomeOwner(UUID id){
        
        for (HomeOwner o: homeOwners){
            if (o.getId().equals(id)){
                return o;
            }
        }
        return null;

    }

    public void addStudent(Student newStudent){
        students.add(newStudent);
    }
    public void addHomeOwner(HomeOwner newOwner){
        homeOwners.add(newOwner);
    }

    public boolean emailExists(String email){
        
        String newEmail = email.trim().toLowerCase();

        for (Student s : students){
            String ExistingEmail = s.getEmail().trim().toLowerCase();
            if (ExistingEmail.equals(newEmail)){
                return true;
            }
        }
        for (HomeOwner o : homeOwners){
            String ExistingEmail = o.getEmail().trim().toLowerCase();
            if (ExistingEmail.equals(newEmail)){
                return true;
            }
        }
        return false;
    }
}
