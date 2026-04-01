import java.util.*;
class book{
    int ISBN;
    float price;
    String title, author;

    book(int ISBN, float price, String title, String author) {
        this.ISBN = ISBN;
        this.price = price;
        this.title = title;
        this.author = author;
        }
    }

public class ex03 {
    
    static class bookManager{
        book[] books = new book [100];
        int count = 0;
        Scanner ip = new Scanner(System.in);

        public void viewBook(){
            System.out.println("===============================================================================================");
            System.out.printf("| %-10s | %-12s | %-40s | %-20s |\n", "ISBN", "Price", "Title", "Author");
            System.out.println("===============================================================================================");
            for (int i = 0; i < count; i++) {
                book b = books[i];
                System.out.printf("| %-10d | %-12s | %-40s | %-20s |\n", b.ISBN, b.price, b.title, b.author);
            }
            System.out.println("===============================================================================================");
        }

        public void addBook(){
            System.out.println("==== Add a new book ====");
            System.out.print("ISBN: "); 
            int ISBN = ip.nextInt();

            System.out.print("Price: "); 
            float price = ip.nextFloat();
            ip.nextLine();  // Consume the leftover newline

            System.out.print("Title: "); 
            String title = ip.nextLine();

            System.out.print("Author: "); 
            String author = ip.nextLine();

            books[count++] = new book(ISBN, price, title, author);
            System.out.println("Book added.");
        }

        public void updateBook(){
            System.out.println("==== Update a book ====");
            while (true) {
                System.out.print("Input book ISBN: ");
                int ISBN = ip.nextInt();
                int index = -1;
                for (int i = 0; i < count; i++) {
                    if (books[i].ISBN == ISBN) { index = i; break; }
                }
                if (index == -1) {
                    System.out.println("Book is not found. Try again");
                } 
                else {
                    book b = books[index];
                    System.out.println("The following book will be updated.");
                    System.out.printf("| %-10d | %-12f | %-40s | %-20s |\n", b.ISBN, b.price, b.title, b.author);
                    
                    System.out.print("New Price: "); 
                    float price = ip.nextFloat();
                    ip.nextLine();  // Consume the leftover newline

                    System.out.print("New Title: "); 
                    String title = ip.nextLine();

                    System.out.print("New Author: "); 
                    String author = ip.nextLine();

                    books[index] = new book(ISBN, price, title, author);
                    System.out.println("Book updated.");
                    break;
                }
            }
        }

        public void run(){
            books[count++] = new book(123456, 20, "Harry Potter and the prisoner of Azkaban", "J.K. Rowling");
            books[count++] = new book(246810, 15, "Diary of a Wimpy Kid: Old Skool", "Jeff Kinney");
            books[count++] = new book(135791, 10, "Project Hail Mary", "Andy Weir");
            
            int choice;
            do {
                System.out.println("==== Book Manager ====");
                System.out.println("1. View all books");
                System.out.println("2. Add a new book");
                System.out.println("3. Update a book");
                System.out.println("4. Exit");
                System.out.print("Input your choice: ");
                choice = ip.nextInt();
                switch (choice) {
                    case 1: viewBook(); break;
                    case 2: addBook(); break;
                    case 3: updateBook(); break;
                    case 4: System.out.println("Exiting..."); 
                    break;
                    default: System.out.println("Invalid choice. Try again.");
                }
            } while (choice != 4);
        }
    }

    public static void main(String[] args) {
        bookManager manager = new bookManager();
        manager.run();
    }
}
