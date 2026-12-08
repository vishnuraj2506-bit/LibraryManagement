import java.util.List;
import java.util.Scanner;

public class LibraryController {
    public static void main(String[] args) {
        LibraryService library = new LibraryService();
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt(input, "Choose an option: ");

            switch (choice) {
                case 1:
                    addBook(input, library);
                    break;
                case 2:
                    showAvailableBooks(library);
                    break;
                case 3:
                    searchBookById(input, library);
                    break;
                case 4:
                    searchBookByName(input, library);
                    break;
                case 5:
                    issueBook(input, library);
                    break;
                case 6:
                    returnBook(input, library);
                    break;
                case 7:
                    deleteBook(input, library);
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Please choose a listed option.");
            }
            System.out.println();
        }
        input.close();
    }

    private static void showMenu() {
        System.out.println("=== Library Management System ===");
        System.out.println("1. Add a book");
        System.out.println("2. Display available books");
        System.out.println("3. Search by book ID");
        System.out.println("4. Search by book name");
        System.out.println("5. Issue a book");
        System.out.println("6. Return a book");
        System.out.println("7. Delete a book");
        System.out.println("0. Exit");
    }

    private static void addBook(Scanner input, LibraryService library) {
        int id = readInt(input, "Book ID: ");
        String name = readText(input, "Book name: ");
        String author = readText(input, "Author name: ");
        String category = readText(input, "Category: ");
        if (library.addBook(new BookEntity(id, name, author, category))) {
            System.out.println("Book added.");
        } else {
            System.out.println("That book ID already exists.");
        }
    }

    private static void showAvailableBooks(LibraryService library) {
        List<BookEntity> books = library.getAvailableBooks();
        if (books.isEmpty()) {
            System.out.println("There are no available books.");
            return;
        }
        for (BookEntity book : books) System.out.println(book);
    }

    private static void searchBookById(Scanner input, LibraryService library) {
        int id = readInt(input, "Book ID to find: ");
        BookEntity book = library.searchById(id);
        System.out.println(book == null ? "Book not found." : book);
    }

    private static void searchBookByName(Scanner input, LibraryService library) {
        String name = readText(input, "Book name to search: ");
        List<BookEntity> matches = library.searchByName(name);
        if (matches.isEmpty()) {
            System.out.println("No books found with that name.");
            return;
        }
        for (BookEntity book : matches) System.out.println(book);
    }

    private static void issueBook(Scanner input, LibraryService library) {
        int bookId = readInt(input, "Book ID to issue: ");
        int studentId = readInt(input, "Student ID: ");
        String studentName = readText(input, "Student name: ");
        if (library.issueBook(bookId, studentId, studentName)) {
            System.out.println("Book issued to " + studentName + ".");
        } else {
            System.out.println("Book could not be issued. Check that it exists and is available.");
        }
    }

    private static void returnBook(Scanner input, LibraryService library) {
        int bookId = readInt(input, "Book ID to return: ");
        BookIssue issue = library.getIssue(bookId);
        if (issue == null) {
            System.out.println("This book has not been issued.");
            return;
        }
        System.out.println("Currently issued to: " + issue);
        int studentId = readInt(input, "Student ID returning it: ");
        if (library.returnBook(bookId, studentId)) {
            System.out.println("Book returned.");
        } else {
            System.out.println("Student ID does not match the issue record.");
        }
    }

    private static void deleteBook(Scanner input, LibraryService library) {
        int id = readInt(input, "Book ID to delete: ");
        System.out.println(library.deleteBook(id));
    }

    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private static String readText(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
}
