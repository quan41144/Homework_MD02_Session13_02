package hwss1302;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AttendanceManager manager = new AttendanceManager();
        Scanner sc = new Scanner(System.in);
        int choice;
        while (true) {
            System.out.println("*************** MENU QUẢN LÝ ĐIỂM DANH ***************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("New ID: ");
                    String id1 = sc.nextLine();
                    System.out.print("New Name: ");
                    String name1 = sc.nextLine();
                    System.out.print("New Email: ");
                    String email1 = sc.nextLine();
                    manager.add(new Student(id1, name1, email1));
                    break;
                case 2:
                    System.out.print("ID to update: ");
                    String id2 = sc.nextLine();
                    boolean isExist = false;
                    for (int i = 0; i < manager.studentList.size(); i++) {
                        if (manager.studentList.get(i).getId().equals(id2)) {
                            System.out.print("New Name: ");
                            String name2 = sc.nextLine();
                            System.out.print("New Email: ");
                            String email2 = sc.nextLine();
                            manager.update(i, new Student(id2, name2, email2));
                            isExist = true;
                            break;
                        }
                    }
                    if (!isExist) {
                        System.out.println("id not found");
                    }
                    break;
                case 3:
                    System.out.println("ID to delete: ");
                    String id3 = sc.nextLine();
                    boolean isDeleted = false;
                    for (int i = 0; i < manager.studentList.size(); i++) {
                        if (manager.studentList.get(i).getId().equals(id3)) {
                            manager.delete(i);
                            isDeleted = true;
                            break;
                        }
                    }
                    if (!isDeleted) {
                        System.out.println("id not found");
                    }
                    break;
                case 4:
                    System.out.println("============== LIST STUDENT ==============");
                    manager.display();
                    break;
                case 5:
                    System.out.println("Thoát chương trình");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}
