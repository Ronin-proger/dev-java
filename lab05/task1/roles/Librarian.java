package roles;

public interface Librarian {

    String getName();

    void orderBook(String bookTitle, Supplier supplier);
}
