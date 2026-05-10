package bai4;

public class Rectangle {
    private double width;
    private double height;

    // Constructor dùng 'this' để phân biệt tham số và thuộc tính
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Phương thức tính diện tích
    public double getArea() {
        return width * height;
    }

    // Phương thức tính chu vi
    public double getPerimeter() {
        return 2 * (width + height);
    }

    // Getter cho width và height
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    // Ghi đè phương thức toString để mô tả đối tượng
    @Override
    public String toString() {
        return "Rectangle(width=" + width + ", height=" + height +
                ", area=" + getArea() + ", perimeter=" + getPerimeter() + ")";
    }
}
