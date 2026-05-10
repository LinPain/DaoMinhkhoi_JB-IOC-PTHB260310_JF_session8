import bai1.Student;
import bai2.Book;
import bai3.CurrencyConverter;

public class Main {
    public static void main(String[] args) {
        //BAI1
        Student sv = new Student(1, "Nguyen Van A", 20);
        System.out.println("ID: " + sv.id + ", Name: " + sv.name + ", Age: " + sv.age);

        //BAI2
        Book myBook = new Book("Lap trinh Java", "Nguyen Van B", 150000.5);
        System.out.println("Title: " + myBook.title + ", Author: " + myBook.author + ", Price: " + myBook.price);

        //BAI3
        CurrencyConverter.setRate(25450.0);
        int amountVND = 1000000;
        double resultUSD = CurrencyConverter.toUSD(amountVND);
        System.out.println("So tien VND: " + amountVND);
        System.out.println("Chuyen doi sang USD: " + CurrencyConverter.formatUSD(resultUSD));
    }
}
