package bai6;

import java.util.Scanner;

public class Product {
    private int id;
    private String name;
    private double price;

    // Thuộc tính static dùng để tự động tăng ID cho mỗi sản phẩm mới
    private static int AUTO_ID = 1;

    // Thuộc tính final cố định mã kho
    private final String WAREHOUSE_CODE = "KHO-01";

    // Constructor không tham số
    public Product() {
        this.id = AUTO_ID++; // Gán ID hiện tại rồi mới tăng AUTO_ID lên 1
    }

    // Constructor có tham số name và price
    public Product(String name, double price) {
        this.id = AUTO_ID++; // Tự gán ID và tăng biến đếm tĩnh
        this.name = name;
        this.price = price;
    }

    // Phương thức nhập thông tin
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten san pham: ");
        this.name = sc.nextLine();
        System.out.print("Nhap gia san pham: ");
        this.price = sc.nextDouble();
    }

    // Phương thức in thông tin
    public void print() {
        System.out.printf("ID: %d | Name: %-15s | Price: %-10.2f | Warehouse: %s\n",
                id, name, price, WAREHOUSE_CODE);
    }

    // Getter cho price
    public double getPrice() {
        return price;
    }
}
