package bai6;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> productList = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n--- MENU QUAN LY SAN PHAM ---");
            System.out.println("1. Them san pham moi");
            System.out.println("2. Hien thi danh sach san pham");
            System.out.println("3. Tinh tong gia tri cac san pham");
            System.out.println("0. Thoat");
            System.out.print("Lua chon cua ban: ");
            choice = sc.nextInt();
            sc.nextLine(); // Chống trôi lệnh

            switch (choice) {
                case 1:
                    Product p = new Product();
                    p.input();
                    productList.add(p);
                    System.out.println("Da them san pham thanh cong!");
                    break;
                case 2:
                    System.out.println("\n--- DANH SACH SAN PHAM ---");
                    if (productList.isEmpty()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        for (Product prd : productList) {
                            prd.print();
                        }
                    }
                    break;
                case 3:
                    double total = 0;
                    for (Product prd : productList) {
                        total += prd.getPrice();
                    }
                    System.out.printf("Tong gia tri kho hang: %.2f\n", total);
                    break;
                case 0:
                    System.out.println("Dang thoat chuong trinh...");
                    break;
                default:
                    System.out.println("Lua chon khong hop le, vui long nhap lai!");
            }
        } while (choice != 0);
    }
}
