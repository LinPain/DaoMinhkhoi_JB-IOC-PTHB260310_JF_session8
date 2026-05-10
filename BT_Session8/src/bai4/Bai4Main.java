package bai4;

public class Bai4Main {
    public static void main(String[] args) {
        // Tạo 3 đối tượng Rectangle
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        // In thông tin chi tiết từng hình
        System.out.println("--- Thong tin cac hinh chu nhat ---");
        System.out.println("Hinh 1: " + r1.toString());
        System.out.println("Hinh 2: " + r2.toString());
        System.out.println("Hinh 3: " + r3.toString());

        // Tìm diện tích lớn nhất
        double area1 = r1.getArea();
        double area2 = r2.getArea();
        double area3 = r3.getArea();

        double maxArea = Math.max(area1, Math.max(area2, area3));

        System.out.println("\n--- Ket qua so sanh ---");
        System.out.println("Dien tich lon nhat la: " + maxArea);

        // Kiểm tra xem có bao nhiêu hình có diện tích lớn nhất
        int countMax = 0;
        if (area1 == maxArea) countMax++;
        if (area2 == maxArea) countMax++;
        if (area3 == maxArea) countMax++;

        if (countMax > 1) {
            System.out.println("Co " + countMax + " hinh co dien tich lon nhat bang nhau:");
            if (area1 == maxArea) System.out.println("-> Hinh 1: " + r1.toString());
            if (area2 == maxArea) System.out.println("-> Hinh 2: " + r2.toString());
            if (area3 == maxArea) System.out.println("-> Hinh 3: " + r3.toString());
        } else {
            System.out.print("Doi tuong tuong ung la: ");
            if (area1 == maxArea) System.out.println(r1.toString());
            else if (area2 == maxArea) System.out.println(r2.toString());
            else System.out.println(r3.toString());
        }
    }
}
