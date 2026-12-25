import java.util.ArrayList;
import java.util.Scanner;

/**
 * Student Management System
 * Syntecxhub Java Programming Internship Project
 * Developer: Manish Chouhan
 *
 * A beginner-friendly console application to add, view, search,
 * update, and delete student records using ArrayList.
 */
public class StudentManagementSystem {

    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    // Represents one student record.
    static class Student {
        private final int id;
        private String name;
        private int age;
        private String course;
        private String email;

        Student(int id, String name, int age, String course, String email) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.course = course;
            this.email = email;
        }

        int getId() { return id; }
        String getName() { return name; }
        int getAge() { return age; }
        String getCourse() { return course; }
        String getEmail() { return email; }

        void setName(String name) { this.name = name; }
        void setAge(int age) { this.age = age; }
        void setCourse(String course) { this.course = course; }
        void setEmail(String email) { this.email = email; }
    }

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("======================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM      ");
        System.out.println("          Syntecxhub Project          ");
        System.out.println("======================================");

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    running = false;
                    System.out.println("\nThank you for using the Student Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 6.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("------------------------------------------");
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        String name = readNonEmpty("Enter student name: ");
        int age = readAge("Enter age (1-120): ");
        String course = readNonEmpty("Enter course: ");
        String email = readEmail("Enter email: ");

        Student student = new Student(nextId++, name, age, course, email);
        students.add(student);

        System.out.println("Student added successfully. Assigned ID: " + student.getId());
    }

    private static void viewAllStudents() {
        System.out.println("\n--- Student Records ---");
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.printf("%-5s %-20s %-6s %-20s %-25s%n",
                "ID", "NAME", "AGE", "COURSE", "EMAIL");
        System.out.println("-------------------------------------------------------------------------------");

        for (Student student : students) {
            System.out.printf("%-5d %-20s %-6d %-20s %-25s%n",
                    student.getId(),
                    shorten(student.getName(), 19),
                    student.getAge(),
                    shorten(student.getCourse(), 19),
                    shorten(student.getEmail(), 24));
        }
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        int id = readInt("Enter student ID: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student with ID " + id + " was not found.");
        } else {
            displayStudentDetails(student);
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = readInt("Enter student ID to update: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student with ID " + id + " was not found.");
            return;
        }

        System.out.println("Press Enter to keep the current value.");
        System.out.print("Name [" + student.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) student.setName(name);

        while (true) {
            System.out.print("Age [" + student.getAge() + "]: ");
            String ageInput = scanner.nextLine().trim();
            if (ageInput.isEmpty()) break;
            try {
                int age = Integer.parseInt(ageInput);
                if (age >= 1 && age <= 120) {
                    student.setAge(age);
                    break;
                }
                System.out.println("Age must be between 1 and 120.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }

        System.out.print("Course [" + student.getCourse() + "]: ");
        String course = scanner.nextLine().trim();
        if (!course.isEmpty()) student.setCourse(course);

        while (true) {
            System.out.print("Email [" + student.getEmail() + "]: ");
            String email = scanner.nextLine().trim();
            if (email.isEmpty()) break;
            if (isValidEmail(email)) {
                student.setEmail(email);
                break;
            }
            System.out.println("Please enter a valid email address.");
        }

        System.out.println("Student record updated successfully.");
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = readInt("Enter student ID to delete: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student with ID " + id + " was not found.");
            return;
        }

        System.out.print("Delete " + student.getName() + "? (Y/N): ");
        String confirmation = scanner.nextLine().trim();

        if (confirmation.equalsIgnoreCase("Y")) {
            students.remove(student);
            System.out.println("Student record deleted successfully.");
        } else {
            System.out.println("Delete operation cancelled.");
        }
    }

    private static Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) return student;
        }
        return null;
    }

    private static void displayStudentDetails(Student student) {
        System.out.println("\nStudent Details");
        System.out.println("ID     : " + student.getId());
        System.out.println("Name   : " + student.getName());
        System.out.println("Age    : " + student.getAge());
        System.out.println("Course : " + student.getCourse());
        System.out.println("Email  : " + student.getEmail());
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static int readAge(String prompt) {
        while (true) {
            int age = readInt(prompt);
            if (age >= 1 && age <= 120) return age;
            System.out.println("Age must be between 1 and 120.");
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static String readEmail(String prompt) {
        while (true) {
            System.out.print(prompt);
            String email = scanner.nextLine().trim();
            if (isValidEmail(email)) return email;
            System.out.println("Please enter a valid email address (example: name@example.com).");
        }
    }

    private static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private static String shorten(String value, int maxLength) {
        if (value.length() <= maxLength) return value;
        return value.substring(0, maxLength - 3) + "...";
    }
}
