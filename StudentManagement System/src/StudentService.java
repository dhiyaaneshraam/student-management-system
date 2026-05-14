import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;

public class StudentService {

    private StudentRepository repository;

    public StudentService() {
        this.repository = new StudentRepository();
    }

    public void addStudent(Student s) {
        repository.addStudent(s);
    }

    public void displayAll() {
        List<Student> students = repository.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        System.out.println("\n📋 All Students:");
        students.forEach(s -> System.out.println(s));
    }

    public void searchByName(String name) {
        List<Student> result = repository.getAllStudents()
                .stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .toList();
        if (result.isEmpty()) {
            System.out.println("❌ No student found with name: " + name);
        } else {
            System.out.println("\n🔍 Search Result:");
            result.forEach(s -> System.out.println(s));
        }
    }

    public void averageMarks() {
        List<Student> students = repository.getAllStudents();
        OptionalDouble avg = students.stream()
                .mapToDouble(Student::getMarks)
                .average();
        avg.ifPresent(a -> System.out.printf("📊 Average Marks: %.2f%n", a));
    }

    public void topStudent() {
        List<Student> students = repository.getAllStudents();
        students.stream()
                .max(Comparator.comparingDouble(Student::getMarks))
                .ifPresent(s -> System.out.println("🏆 Top Student: " + s));
    }

    public void deleteStudent(int id) {
        repository.deleteStudent(id);
    }

    public void updateMarks(int id, double marks) {
        repository.updateMarks(id, marks);
    }

    public void viewStudentDetails(int id) {
        List<Student> students = repository.getAllStudents();
        students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .ifPresentOrElse(s -> {
                    System.out.println("\n╔══════════════════════════════╗");
                    System.out.println("       🎓 STUDENT DETAILS        ");
                    System.out.println("╠══════════════════════════════╣");
                    System.out.println("  ID      : " + s.getId());
                    System.out.println("  Name    : " + s.getName());
                    System.out.println("  Age     : " + s.getAge());
                    System.out.println("  Course  : " + s.getCourse());
                    System.out.println("  Marks   : " + s.getMarks());
                    System.out.println("  Grade   : " + s.getGrade());
                    System.out.println("╚══════════════════════════════╝");
                }, () -> System.out.println("❌ Student not found!"));
    }
}