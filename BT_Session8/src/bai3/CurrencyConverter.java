package bai3;

public class CurrencyConverter {
    // Thuộc tính tĩnh lưu tỉ giá (mặc định ví dụ: 1 USD = 25000 VND)
    private static double rate = 25000.0;

    // Phương thức tĩnh để đặt tỉ giá
    public static void setRate(double r) {
        if (r > 0) {
            rate = r;
            System.out.println("Cap nhat ti gia thanh cong: 1 USD = " + rate + " VND");
        } else {
            System.out.println("Ti gia phai lon hon 0!");
        }
    }

    // Phương thức tĩnh lấy tỉ giá hiện hành
    public static double getRate() {
        return rate;
    }

    // Chuyển đổi VND -> USD theo yêu cầu (toUSD(int vnd))
    public static double toUSD(int vnd) {
        return (double) vnd / rate;
    }

    // Phương thức làm tròn và định dạng tiền tệ (2 chữ số thập phân)
    public static String formatUSD(double usd) {
        return String.format("%.2f USD", usd);
    }
}
