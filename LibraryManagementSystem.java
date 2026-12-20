import java.io.*;
import java.util.*;

// Book class
class Book implements Serializable {
    private int id;
    private String title;
    private String author;
    private boolean issued;

    // Constructor
    public Book(int id, String title, String author) 
    {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    public int getId() 
    {
        return id;
    }

    public String getTitle() 
    {
        return title;
    }

    public String getAuthor() 
    {
        return author;
    }

    public boolean isIssued() 
    {
        return issued;
    }

    public void issueBook()
    {
        issued = true;
    }
    public void returnBook() {
        issued = false;
    }

    // Display book
    public void displayBook() 
    {
        System.out.printf("%-8d %-25s %-20s %-12s%n",
                id,
                title,
                author,
                issued ? "Issued" : "Available");
    }
}


// Library class
class Library {

    private ArrayList<Book> books = new ArrayList<>();

    private final String FILE_NAME = "books.dat";

    // Add book
    public void addBook(Book book) {

        if (searchById(book.getId()) != null) 
        {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Search book by ID
    public Book searchById(int id) {
        for (Book book : books) 
        {
            if (book.getId() == id) 
            {
                return book;
            }
        }
        return null;
    }

    // Search book by title
    public void searchByTitle(String title) {
        boolean found = false;
        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) 
            {
                book.displayBook();
                found = true;
            }
        }

        if (!found) 
        {
            System.out.println("Book not found!");
        }
    }

    // Search book by author
    public void searchByAuthor(String author) {
        boolean found = false;
        for (Book book : books) 
        {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                book.displayBook();
                found = true;
            }
        }
        if (!found) 
        {
            System.out.println("Book not found!");
        }
    }

    // Display all books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n--------------------------------------------------------------");
        System.out.printf("%-8s %-25s %-20s %-12s%n",
                "ID", "TITLE", "AUTHOR", "STATUS");
        System.out.println("--------------------------------------------------------------");

        for (Book book : books) {
            book.displayBook();
        }

        System.out.println("--------------------------------------------------------------");
    }

    // Issue book
    public void issueBook(int id) {

        Book book = searchById(id);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (book.isIssued()) {
            System.out.println("Book is already issued!");
        }
        else {
            book.issueBook();
            System.out.println("Book issued successfully!");
        }
    }

    // Return book
    public void returnBook(int id) {

        Book book = searchById(id);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (!book.isIssued()) {
            System.out.println("Book is already available!");
        }
        else {
            book.returnBook();
            System.out.println("Book returned successfully!");
        }
    }

    // Remove book
    public void removeBook(int id) {

        Book book = searchById(id);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else {
            books.remove(book);
            System.out.println("Book removed successfully!");
        }
    }

    // Sort books by title
    public void sortByTitle() {

        Collections.sort(books,
                Comparator.comparing(Book::getTitle));

        System.out.println("Books sorted by title.");
    }

    // Sort books by ID
    public void sortById() {

        Collections.sort(books,
                Comparator.comparingInt(Book::getId));

        System.out.println("Books sorted by ID.");
    }

    // Save books to file
    public void saveToFile() {

        try {

            ObjectOutputStream output =
                    new ObjectOutputStream(
                            new FileOutputStream(FILE_NAME));

            output.writeObject(books);

            output.close();

            System.out.println("Books saved to file successfully!");

        }
        catch (IOException e) {
            System.out.println("Error while saving file.");
        }
    }

    // Load books from file
    @SuppressWarnings("unchecked")
    public void loadFromFile() {

        try {

            ObjectInputStream input =
                    new ObjectInputStream(
                            new FileInputStream(FILE_NAME));

            books = (ArrayList<Book>) input.readObject();

            input.close();

            System.out.println("Books loaded from file successfully!");

        }
        catch (FileNotFoundException e) {

            System.out.println("No previous data found.");

        }
        catch (IOException | ClassNotFoundException e) {

            System.out.println("Error while loading file.");
        }
    }
}


// Main class
public class LibraryManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        // Load previous data
        library.loadFromFile();
        int op;
        do {

            System.out.println("\n==========================================");
            System.out.println("       LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==========================================");

            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Search Book by Author");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Remove Book");
            System.out.println("9. Sort Books by Title");
            System.out.println("10. Sort Books by ID");
            System.out.println("11. Save Books");
            System.out.println("0. Exit");
            System.out.print("\nEnter your choice: ");
            op = sc.nextInt();

            System.out.println();

            switch (op) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    Book book = new Book(id, title, author);
                    library.addBook(book);
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();
                    Book foundBook = library.searchById(searchId);
                    if (foundBook != null) 
                    {
                        System.out.println("\nBook Found:");
                        System.out.println("--------------------------------");
                        foundBook.displayBook();
                    }
                    else
                    {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Book Title: ");
                    String searchTitle = sc.nextLine();
                    System.out.println("\nSearch Result:");
                    library.searchByTitle(searchTitle);
                    break;

                case 5:
                    System.out.print("Enter Author Name: ");
                    String searchAuthor = sc.nextLine();
                    System.out.println("\nSearch Result:");
                    library.searchByAuthor(searchAuthor);
                    break;

                case 6:
                    System.out.print("Enter Book ID: ");
                    int issueId = sc.nextInt();
                    library.issueBook(issueId);
                    break;

                case 7:
                    System.out.print("Enter Book ID: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId);
                    break;

                case 8:
                    System.out.print("Enter Book ID: ");
                    int removeId = sc.nextInt();
                    library.removeBook(removeId);
                    break;

                case 9:
                    library.sortByTitle();
                    break;

                case 10:
                    library.sortById();
                    break;

                case 11:
                    library.saveToFile();
                    break;

                case 0:
                    library.saveToFile();
                    System.out.println("Thank you for using Library Management System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (op!= 0);
        sc.close();
    }
}