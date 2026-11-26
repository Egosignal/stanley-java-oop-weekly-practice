package week06;

/** Book with private fields and controlled updates. */
public class Book {
    private final String isbn;
    private String title;
    private boolean checkedOut;

    public Book(String isbn, String title) {
        if (isbn == null || isbn.trim().isEmpty()) throw new IllegalArgumentException("ISBN is required");
        this.isbn = isbn.trim();
        setTitle(title);
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public boolean isCheckedOut() { return checkedOut; }
    public void setTitle(String value) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("Title is required");
        title = value.trim();
    }
    public void checkOut() { if (checkedOut) throw new IllegalStateException("Book already checked out"); checkedOut = true; }
    public void returnBook() { checkedOut = false; }
}
