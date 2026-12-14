import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private final String fileName = "students.txt";

    public void saveStudents(ArrayList<Student> students)
            throws IOException {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            for (Student student : students) {
                writer.println(
                        student.getStudentId() + "," +
                                student.getName() + "," +
                                student.getCourse() + "," +
                                student.getGrade());
            }
        }
    }

    public ArrayList<Student> loadStudents() throws IOException {

        ArrayList<Student> students = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    String id = data[0];
                    String name = data[1];
                    String course = data[2];
                    double grade = Double.parseDouble(data[3]);

                    students.add(
                            new Student(id, name, course, grade));
                }
            }
        }

        return students;
    }
}
