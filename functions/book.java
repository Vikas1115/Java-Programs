package functions;
// desine a book class that demonstrate the use of constructors to initialize object the book will have attributes like title ,author and prize use default constructor that initialize  default value and parameterized constructor that initialize attribute with special value
    import java.util.Scanner;
class Book {
    String title;
    String author;
    double price;
    Book() {
        title = "Unknown Title";
        author = "Unknown Author";
        price = 0.0;
    }
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + price);
        System.out.println("----------------------------");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book b1 = new Book();
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        System.out.print("Enter Book Price: ");
        double price = sc.nextDouble();
        Book b2 = new Book(title, author, price);
        System.out.println("\n--- Default Book Details ---");
        b1.display();

        System.out.println("--- User Entered Book Details ---");
        b2.display();

        sc.close();
    }
}

