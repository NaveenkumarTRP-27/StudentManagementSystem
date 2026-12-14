public interface StudentOperations {

    boolean enrolStudent(Student student);

    boolean updateGrade(String studentId, double grade);

    Student searchStudent(String studentId);

    void displayAllStudents();

    void generateReport();
}
