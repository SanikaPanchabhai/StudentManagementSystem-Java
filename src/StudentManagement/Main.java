package StudentManagement;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final AdminService adminService = new AdminService();
    private static final StudentService studentService = new StudentService();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Student Management System ===");

        if (!login()) {
            System.out.println("Authentication failed. Exiting.");
            return;
        }

        while (true) {
            showMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": addStudentUI(); break;
                case "2": updateStudentUI(); break;
                case "3": deleteStudentUI(); break;
                case "4": viewAllUI(); break;
                case "5": searchUI(); break;
                case "6": System.out.println("Exiting... Bye!"); sc.close(); return;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static boolean login() {
        System.out.print("Username: ");
        String user = sc.nextLine().trim();
        System.out.print("Password: ");
        String pass = sc.nextLine().trim();
        boolean auth = adminService.authenticate(user, pass);
        if (auth) System.out.println("Login successful. Welcome, " + user + "!");
        else System.out.println("Login failed.");
        return auth;
    }

    private static void showMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. Update Student");
        System.out.println("3. Delete Student");
        System.out.println("4. View All Students");
        System.out.println("5. Search Students by Name");
        System.out.println("6. Exit");
        System.out.print("Choose: ");
    }

    private static void addStudentUI() {
        System.out.println("\n-- Add Student --");
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Age: ");
        int age = parseIntInput();
        System.out.print("Course: ");
        String course = sc.nextLine().trim();
        System.out.print("City: ");
        String city = sc.nextLine().trim();

        Student s = new Student(name, age, course, city);
        if (studentService.addStudent(s)) {
            System.out.println("Student added successfully with ID: " + s.getStudentId());
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void updateStudentUI() {
        System.out.println("\n-- Update Student --");
        System.out.print("Student ID to update: ");
        int id = parseIntInput();
        Student s = studentService.getStudentById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Current: " + s);
        System.out.print("New Name (leave blank to keep): ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) s.setName(name);
        System.out.print("New Age (leave blank to keep): ");
        String ageStr = sc.nextLine().trim();
        if (!ageStr.isEmpty()) s.setAge(Integer.parseInt(ageStr));
        System.out.print("New Course (leave blank to keep): ");
        String course = sc.nextLine().trim();
        if (!course.isEmpty()) s.setCourse(course);
        System.out.print("New City (leave blank to keep): ");
        String city = sc.nextLine().trim();
        if (!city.isEmpty()) s.setCity(city);

        if (studentService.updateStudent(s)) System.out.println("Updated successfully.");
        else System.out.println("Update failed.");
    }

    private static void deleteStudentUI() {
        System.out.println("\n-- Delete Student --");
        System.out.print("Student ID to delete: ");
        int id = parseIntInput();
        Student s = studentService.getStudentById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("About to delete: " + s);
        System.out.print("Confirm (y/n): ");
        String c = sc.nextLine().trim();
        if (c.equalsIgnoreCase("y")) {
            if (studentService.deleteStudent(id)) System.out.println("Deleted successfully.");
            else System.out.println("Delete failed.");
        } else System.out.println("Cancelled.");
    }

    private static void viewAllUI() {
        System.out.println("\n-- All Students --");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) System.out.println("No students found.");
        else {
            System.out.println("ID | Name | Age | Course | City");
            System.out.println("-------------------------------------------");
            students.forEach(s -> System.out.println(s.toString()));
        }
    }

    private static void searchUI() {
        System.out.print("\nEnter name or partial name to search: ");
        String term = sc.nextLine().trim();
        List<Student> list = studentService.searchByName(term);
        if (list.isEmpty()) System.out.println("No results.");
        else {
            System.out.println("ID | Name | Age | Course | City");
            System.out.println("-------------------------------------------");
            list.forEach(s -> System.out.println(s.toString()));
        }
    }

    private static int parseIntInput() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }
}
