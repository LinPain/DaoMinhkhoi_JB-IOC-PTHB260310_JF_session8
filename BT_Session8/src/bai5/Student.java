package bai5;

import java.util.Scanner;

public class Student {
    private int id;
    private String name;
    private double gpa;

    // Thuộc tính tĩnh để đếm số lượng sinh viên
    public static int countStudent = 0;

    // Hằng số cho mỗi đối tượng
    public final double SCORE_FACTOR = 0.25;

    // Constructor không tham số
    public Student() {
        countStudent++; // Tăng biến đếm mỗi khi một đối tượng được tạo
    }

    // Constructor có 3 tham số, gọi lại constructor không tham số
    public Student(int id, String name, double gpa) {
        this(); // Gọi Student() để tăng countStudent
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    // Nhập thông tin từ bàn phím
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ID: ");
        this.id = sc.nextInt();
        sc.nextLine(); // Xóa bộ nhớ đệm
        System.out.print("Nhap Name: ");
        this.name = sc.nextLine();
        System.out.print("Nhap GPA: ");
        this.gpa = sc.nextDouble();
    }

    // In thông tin
    public void print() {
        System.out.printf("ID: %d | Name: %-15s | GPA: %.2f | Factor: %.2f\n",
                id, name, gpa, SCORE_FACTOR);
    }

    // Getter cho GPA
    public double getGpa() {
        return gpa;
    }

    // Phương thức tĩnh lấy tổng số sinh viên
    public static int getTotalStudent() {
        return countStudent;
    }
}
