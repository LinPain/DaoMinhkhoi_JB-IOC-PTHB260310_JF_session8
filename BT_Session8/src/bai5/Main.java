package bai5;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n--- MENU QUAN LY SINH VIEN ---");
            System.out.println("1. Them sinh vien moi");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Xem tong so sinh vien (static)");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Student s = new Student(); // Gọi constructor không tham số
                    s.input();
                    list.add(s);
                    break;
                case 2:
                    System.out.println("\nDANH SACH SINH VIEN:");
                    for (Student st : list) {
                        st.print();
                    }
                    break;
                case 3:
                    // Gọi thông qua tên lớp vì là phương thức static
                    System.out.println("\nTong so sinh vien hien tai: " + Student.getTotalStudent());
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 0);
    }
}
