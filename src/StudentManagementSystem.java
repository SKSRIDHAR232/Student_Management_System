import java.io.*;
import java.util.*;

public class StudentManagementSystem {
    private static final String FILE_NAME = "students.dat";
    private static List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        loadStudents();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1 -> addStudent(sc);
                case 2 -> viewStudents();
                case 3 -> searchStudent(sc);
                case 4 -> updateStudent(sc);
                case 5 -> deleteStudent(sc);
                case 6 -> saveStudents();
                default -> System.out.println("Invalid choice, try again.");
            }
        } while(choice != 6);
    }

    private static void addStudent(Scanner sc) {
        System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: "); String name = sc.nextLine();
        System.out.print("Enter Age: "); int age = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Course: "); String course = sc.nextLine();
        students.add(new Student(id, name, age, course));
        System.out.println("Student added.");
    }

    private static void viewStudents() {
        if(students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\nID | Name | Age | Course");
        for(Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchStudent(Scanner sc) {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();
        for(Student s : students) {
            if(s.getId() == id) {
                System.out.println("Student found: " + s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static void updateStudent(Scanner sc) {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt(); sc.nextLine();
        for(Student s : students) {
            if(s.getId() == id) {
                System.out.print("Enter New Name: "); s.setName(sc.nextLine());
                System.out.print("Enter New Age: "); s.setAge(sc.nextInt()); sc.nextLine();
                System.out.print("Enter New Course: "); s.setCourse(sc.nextLine());
                System.out.println("Student updated.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static void deleteStudent(Scanner sc) {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        boolean removed = students.removeIf(s -> s.getId() == id);
        if(removed)
            System.out.println("Student deleted.");
        else
            System.out.println("Student not found.");
    }

    @SuppressWarnings("unchecked")
    private static void loadStudents() {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (List<Student>) ois.readObject();
        } catch(Exception e) {
            students = new ArrayList<>();
        }
    }

    private static void saveStudents() {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch(Exception e) {
            System.out.println("Error saving data.");
        }
    }
}
