import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LibraryService {
    private final Map<Integer, BookEntity> books = new LinkedHashMap<>();
    // The book ID is the key, so one book cannot be issued to two students at once.
    private final Map<Integer, BookIssue> activeIssues = new LinkedHashMap<>();

    public boolean addBook(BookEntity book) {
        if (book == null || books.containsKey(book.getBookId())) {
            return false;
        }
        books.put(book.getBookId(), book);
        return true;
    }

    public List<BookEntity> getAvailableBooks() {
        List<BookEntity> available = new ArrayList<>();
        for (BookEntity book : books.values()) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    public BookEntity searchById(int bookId) {
        return books.get(bookId);
    }

    public List<BookEntity> searchByName(String name) {
        List<BookEntity> matches = new ArrayList<>();
        if (name == null) return matches;
        for (BookEntity book : books.values()) {
            if (book.getBookName().toLowerCase().contains(name.toLowerCase())) {
                matches.add(book);
            }
        }
        return matches;
    }

    public boolean issueBook(int bookId, int studentId, String studentName) {
        BookEntity book = books.get(bookId);
        if (book == null || !book.isAvailable() || studentName == null || studentName.trim().isEmpty()) {
            return false;
        }
        book.setAvailable(false);
        activeIssues.put(bookId, new BookIssue(studentId, studentName.trim(), bookId));
        return true;
    }

    public BookIssue getIssue(int bookId) {
        return activeIssues.get(bookId);
    }

    public boolean returnBook(int bookId, int studentId) {
        BookIssue issue = activeIssues.get(bookId);
        BookEntity book = books.get(bookId);
        if (issue == null || book == null || issue.getStudentId() != studentId) {
            return false;
        }
        activeIssues.remove(bookId);
        book.setAvailable(true);
        return true;
    }

    public String deleteBook(int bookId) {
        BookEntity book = books.get(bookId);
        if (book == null) return "Book not found.";
        if (!book.isAvailable()) return "Cannot delete this book because it is currently issued.";
        books.remove(bookId);
        return "Book deleted.";
    }
}
