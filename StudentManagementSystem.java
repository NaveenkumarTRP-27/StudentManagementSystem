import java.util.Scanner;

public class StudentManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Enrol Student");
            System.out.println("2. Add / Update Grade");
            System.out.println("3. Search Student");
            System.out.println("4. Generate Student Report");
            System.out.println("5. Display All Students");
            System.out.println("6. Save Data");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid number: ");
                sc.nextLine();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    Student student = new Student(id, name, course, -1);

                    if (manager.enrolStudent(student)) {
                        System.out.println("Student enrolled successfully!");
                    } else {
                        System.out.println("Student ID already exists.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    String gradeId = sc.nextLine();

                    System.out.print("Enter Grade (0-100): ");

                    while (!sc.hasNextDouble()) {
                        System.out.print("Enter a valid grade: ");
                        sc.nextLine();
                    }

                    double grade = sc.nextDouble();
                    sc.nextLine();

                    if (manager.updateGrade(gradeId, grade)) {
                        System.out.println("Grade updated successfully!");
                    } else {
                        System.out.println("Invalid grade or student ID.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    String searchId = sc.nextLine();

                    Student found = manager.searchStudent(searchId);

                    if (found != null) {
                        System.out.println("\nStudent Found:");
                        found.display();
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    manager.generateReport();
                    break;

                case 5:
                    manager.displayAllStudents();
                    break;

                case 6:
                    manager.saveData();
                    break;

                case 7:
                    manager.saveData();
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
