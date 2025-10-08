import java.util.*;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    // Add a new student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("✅ Student added successfully!");
    }

    // Display all students
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No student records found!");
        } else {
            System.out.println("\n--- Student List ---");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    // Search by ID
    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // Update student info
    public void updateStudent(int id, String name, int age, String course) {
        Student s = searchStudent(id);
        if (s != null) {
            s.setName(name);
            s.setAge(age);
            s.setCourse(course);
            System.out.println("✅ Student details updated successfully!");
        } else {
            System.out.println("⚠️ Student not found!");
        }
    }

    // Delete student
    public void deleteStudent(int id) {
        Student s = searchStudent(id);
        if (s != null) {
            students.remove(s);
            System.out.println("🗑️ Student deleted successfully!");
        } else {
            System.out.println("⚠️ Student not found!");
        }
    }
}
