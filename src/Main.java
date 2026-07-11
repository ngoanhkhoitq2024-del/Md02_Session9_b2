import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Book[] books = new Book[3];

        for (int i = 0; i<3; i++) {
            System.out.println("\nNhập thông tin sách thứ " + (i + 1));
            System.out.print("Nhập Title: ");
            String title = scanner.nextLine();
            System.out.print("Nhập Author: ");
            String author = scanner.nextLine();
            System.out.print("Nhập Price: ");
            Double price = Double.parseDouble(scanner.nextLine());

            books[i] = new Book(title, author, price);
        }
        System.out.println("\n----- LIST OF BOOKS -----");
        for (Book book : books)
            book.printInfo();
    }
}