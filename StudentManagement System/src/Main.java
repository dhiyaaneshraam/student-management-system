import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== 📋 Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Name");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Average Marks");
            System.out.println("7. Top Student");
            System.out.println("8. View Student Details");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();
                    System.out.print("Enter Marks: ");
                    double marks = scanner.nextDouble();
                    service.addStudent(new Student(0, name, age, course, marks));
                }
                case 2 -> service.displayAll();
                case 3 -> {
                    System.out.print("Enter Name to Search: ");
                    String name = scanner.nextLine();
                    service.searchByName(name);
                }
                case 4 -> {
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    System.out.print("Enter New Marks: ");
                    double marks = scanner.nextDouble();
                    service.updateMarks(id, marks);
                }
                case 5 -> {
                    System.out.print("Enter Student ID to Delete: ");
                    int id = scanner.nextInt();
                    service.deleteStudent(id);
                }
                case 6 -> service.averageMarks();
                case 7 -> service.topStudent();
                case 8 -> {
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    service.viewStudentDetails(id);
                }
                case 9 -> {
                    System.out.println("👋 Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("❌ Invalid option!");
            }
        }
    }
}