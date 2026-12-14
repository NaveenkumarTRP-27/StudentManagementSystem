public class Student {
    private String studentId;
    private String name;
    private String course;
    private double grade;

    public Student(String studentId, String name, String course, double grade) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public boolean hasGrade() {
        return grade >= 0;
    }

    public void display() {
        System.out.printf("%-12s %-20s %-15s ",
                studentId, name, course);

        if (hasGrade()) {
            System.out.printf("%.2f%n", grade);
        } else {
            System.out.println("Not graded");
        }
    }
}
