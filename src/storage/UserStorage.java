package storage;
import java.util.ArrayList;
import java.util.UUID;
import users.HomeOwner;
import users.Student;

public class UserStorage {
    
    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<HomeOwner> homeOwners = new ArrayList<>();

    public Student findStudentById(UUID id){
        for (Student s: students){
            if (s.getId().equals(id)){
                return s;
            }
        }
        return null;
    }

    public HomeOwner findHomeOwnerById(UUID id){
        for (HomeOwner o: homeOwners){
            if (o.getId().equals(id)){
                return o;
            }
        }
        return null;
    }

    public Student findStudentByEmail(String email){
        
        if (email == null){ return null; }
        String queryEmail = email.trim().toLowerCase();

        for (Student s: students){
            String searchEmail = s.getEmail().trim().toLowerCase();
            if (searchEmail.equals(queryEmail)){
                return s;
            }
        }
        return null;
    }

    public HomeOwner findOwnerByEmail(String email){

        if (email == null){ return null; }
        String queryEmail = email.trim().toLowerCase();

        for (HomeOwner o: homeOwners){
            String searchEmail = o.getEmail().trim().toLowerCase();
            if (searchEmail.equals(queryEmail)){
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
}
