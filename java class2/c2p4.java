import java.util.ArrayList;

class Book {
    String isbn;
    String title;
    String author;
    double price;

    Book(String i, String t, String a, double p) {
        isbn = i;
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println("ISBN : " + isbn);
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price);
    }
}

public class c2p4 {

    static void addBook(ArrayList<Book> books, Book newBook) {
        for (Book b : books) {
            if (b.isbn.equals(newBook.isbn)) {
                System.out.println("Book already exists.");
                return;
            }
        }

        books.add(newBook);
        System.out.println("New book added successfully.");
    }

    static Book search(ArrayList<Book> books, String isbn) {
        for (Book b : books) {
            if (b.isbn.equals(isbn)) {
                return b;
            }
        }
        return null;
    }

    static void displayBooks(ArrayList<Book> books) {
        for (Book b : books) {
            b.display();
            System.out.println("---------");
        }
    }

    static void removeBook(ArrayList<Book> books, String isbn) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).isbn.equals(isbn)) {
                books.remove(i);
                System.out.println("Book removed.");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();

        addBook(books, new Book("D301", "Mathematics", "R.D. Sharma", 800));
        addBook(books, new Book("D302", "Science", "S. Chand", 600));
        addBook(books, new Book("D303", "English", "Dostovesky", 700));

        Book found = search(books, "D302");

        if (found != null) {
            found.display();
        } else {
            System.out.println("Book not found.");
        }

        removeBook(books, "D301");

        displayBooks(books);
    }
}