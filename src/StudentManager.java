import java.io.*;
import java.util.*;

public class StudentManager {
    private List<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.csv";

    // Thêm sinh viên
    public void addStudent(Student s) {
        students.add(s);
    }

    // Xóa sinh viên theo ID
    public void removeStudent(String id) {
        students.removeIf(s -> s.getId().equals(id));
    }

    // Hiển thị danh sách
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (Student s : students) {
            System.out.println(s.getId() + " - " + s.getName() + " - " + s.getAge());
        }
    }

    // Lưu file
    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.toString());
                writer.newLine();
            }
            System.out.println("Đã luu file" + FILE_NAME);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Đọc file
    public void loadFromFile() {
        students.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                students.add(Student.fromCSV(line));
            }
            System.out.println("Đã đọc file " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Không tìm thấy file " + FILE_NAME);
        }
    }
}
