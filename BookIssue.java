public class BookIssue {
    private final int studentId;
    private final String studentName;
    private final int bookId;

    public BookIssue(int studentId, String studentName, int bookId) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.bookId = bookId;
    }

    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public int getBookId() { return bookId; }

    @Override
    public String toString() {
        return "Student ID: " + studentId + " | Student: " + studentName + " | Book ID: " + bookId;
    }
}
