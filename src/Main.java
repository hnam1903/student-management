import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("QUẢN LÝ SINH VIÊN");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Xóa sinh viên theo ID");
            System.out.println("4. Lưu vào file CSV");
            System.out.println("5. Đọc từ file CSV");
            System.out.println("0. Thoát Chương trình");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập ID: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập tuổi: ");
                    int age = sc.nextInt();
                    manager.addStudent(new Student(id, name, age));
                    break;
                case 2:
                    manager.displayStudents();
                    break;
                case 3:
                    System.out.print("Nhập ID cần xóa: ");
                    String removeId = sc.nextLine();
                    manager.removeStudent(removeId);
                    break;
                case 4:
                    manager.saveToFile();
                    break;
                case 5:
                    manager.loadFromFile();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}
