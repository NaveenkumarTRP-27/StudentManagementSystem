import java.util.ArrayList;
import java.io.IOException;

public class StudentManager implements StudentOperations {

    private ArrayList<Student> students;
    private FileHandler fileHandler;

    public StudentManager() {
        students = new ArrayList<>();
        fileHandler = new FileHandler();

        try {
            students = fileHandler.loadStudents();
        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not load student data.");
        }
    }

    @Override
    public boolean enrolStudent(Student student) {

        if (searchStudent(student.getStudentId()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    @Override
    public boolean updateGrade(String studentId, double grade) {

        if (grade < 0 || grade > 100) {
            return false;
        }

        Student student = searchStudent(studentId);

        if (student == null) {
            return false;
        }

        student.setGrade(grade);
        return true;
    }

    @Override
    public Student searchStudent(String studentId) {

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                return student;
            }
        }

        return null;
    }

    @Override
    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n----- ALL STUDENTS -----");
        System.out.printf("%-12s %-20s %-15s %s%n",
                "ID", "Name", "Course", "Grade");

        for (Student student : students) {
            student.display();
        }
    }

    @Override
    public void generateReport() {

        int total = students.size();
        int gradedCount = 0;
        double totalGrade = 0;
        double highestGrade = -1;

        for (Student student : students) {

            if (student.hasGrade()) {
                double grade = student.getGrade();

                totalGrade += grade;
                gradedCount++;

                if (grade > highestGrade) {
                    highestGrade = grade;
                }
            }
        }

        System.out.println("\n----- STUDENT REPORT -----");
        System.out.println("Total Students : " + total);
        System.out.println("Graded Students: " + gradedCount);
        System.out.println("Pending Grades : " + (total - gradedCount));

        if (gradedCount > 0) {
            System.out.printf("Average Grade  : %.2f%n",
                    totalGrade / gradedCount);

            System.out.printf("Highest Grade  : %.2f%n",
                    highestGrade);
        } else {
            System.out.println("No grades available.");
        }
    }

    public void saveData() {

        try {
            fileHandler.saveStudents(students);
            System.out.println("Student data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving student data.");
        }
    }
}
