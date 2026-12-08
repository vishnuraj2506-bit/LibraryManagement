public class BookEntity {
    private final int bookId;
    private String bookName;
    private String authorName;
    private String category;
    private boolean available;

    public BookEntity(int bookId, String bookName, String authorName, String category) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.category = category;
        this.available = true;
    }

    public int getBookId() { return bookId; }
    public String getBookName() { return bookName; }
    public String getAuthorName() { return authorName; }
    public String getCategory() { return category; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "Book ID: " + bookId
                + " | Name: " + bookName
                + " | Author: " + authorName
                + " | Category: " + category
                + " | Status: " + (available ? "Available" : "Issued");
    }
}
