
import java.util.*;

class StudentEntity {
    private int id;
    private String name;
    private String department;

    public StudentEntity(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }

    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public String toString() {
        return "StudentEntity [ID=" + id + ", Name=" + name + ", Dept=" + department + "]";
    }
}

class StudentDAO {
    private Map<Integer, StudentEntity> db = new HashMap<>();

    public void create(StudentEntity s) {
        db.put(s.getId(), s);
        System.out.println("Student added: " + s);
    }

    public StudentEntity read(int id) {
        return db.get(id);
    }

    public void update(int id, String name, String dept) {
        StudentEntity s = db.get(id);
        if (s != null) {
            s.setName(name);
            s.setDepartment(dept);
            System.out.println("Student updated: " + s);
        } else {
            System.out.println("Student not found!");
        }
    }

    public void delete(int id) {
        if (db.remove(id) != null)
            System.out.println("Student deleted with ID: " + id);
        else
            System.out.println("No record found for ID: " + id);
    }

    public void listAll() {
        System.out.println("All Students in DB:");
        db.values().forEach(System.out::println);
    }
}

public class PartB_CRUD {
    public void runCRUDExample() {
        System.out.println("\n=== Part (b): Hibernate-style CRUD Operations ===");
        StudentDAO dao = new StudentDAO();

        dao.create(new StudentEntity(1, "Alice", "CSE"));
        dao.create(new StudentEntity(2, "Bob", "ECE"));
        dao.listAll();

        dao.update(2, "Bob Marley", "AIML");
        dao.read(1);
        dao.delete(1);
        dao.listAll();
    }
}
