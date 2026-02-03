import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Student[] students;
    static int count = 0;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("===== QUAN LY DIEM SINH VIEN =====");
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo hoc luc");
            System.out.println("4. Sap xep theo hoc luc giam dan");
            System.out.println("5. Thoat");
            System.out.print("Chon chuc nang: ");
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    sortByScoreDesc();
                    break;
                case 5:
                    System.out.println("BYE!!!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }while (choice!=5);
    }
    static void inputStudents() {
        System.out.print("Nhap so luong sinh vien: ");
        int n = Integer.parseInt(scanner.nextLine());

        students = new Student[n];
        count = n;
        for (int i = 0; i < n; i++) {
            System.out.println("Sinh vien thu " + (i + 1));

            String id;
            while (true) {
                System.out.print("Nhap ma SV: ");
                id = scanner.nextLine();
                if (id.startsWith("SV") && id.length() == 5) {
                    break;
                }
                System.out.println("Ma SV khong hop le!");
            }

            System.out.print("Nhap ho ten: ");
            String name = scanner.nextLine();

            System.out.print("Nhap diem TB: ");
            double score = Double.parseDouble(scanner.nextLine());

            students[i] = new Student(id, name, score);
        }
    }

    static void displayStudents() {
        if (count == 0) {
            System.out.println("Danh sach rong");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(students[i]);
        }
    }
    static void searchByRank() {
        System.out.print("Nhap hoc luc can tim: ");
        String rank = scanner.nextLine();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (students[i].getRank().equalsIgnoreCase(rank)) {
                System.out.println(students[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay sinh vien");
        }
    }

    static void sortByScoreDesc() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (students[i].getScore() < students[j].getScore()) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }
        System.out.println("Sap xep thanh cong");
    }



}