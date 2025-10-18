package LibraryApplication.dao_fully_commented;
//
//import my_first.models.Book;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Component
//public class BookDAO {
//
//    private final JdbcTemplate jdbcTemplate;
//
//    @Autowired
//    public BookDAO(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }
//
//    public List<Book> index() {
//        return jdbcTemplate.query("SELECT * from books", new BookMapperWithoutOwner());
//    }
//
//    public Book show(int id) {
//        return jdbcTemplate.query("SELECT b.*, p.id, p.full_name FROM Books b LEFT JOIN Person p ON b.person_id = p.id where b.id = ?", new BookMapperWithOwner(), id)
//                .stream().findAny().orElse(null);
//    }
//
//    public void save(Book book) {
//        jdbcTemplate.update("INSERT INTO books(title, author, year) VALUES (?,?,?)", book.getTitle(), book.getAuthor(), book.getYear());
//    }
//
//    public void delete(int id) {
//        jdbcTemplate.update("DELETE FROM books WHERE id = ?", id);
//    }
//
//    public void update(int id, Book book) {
//        jdbcTemplate.update("UPDATE books SET title=?, author=?, year=? WHERE id=?", book.getTitle(), book.getAuthor(), book.getYear(), id);
//    }
//
//    public void assign(int bookId, int personId) {
//        jdbcTemplate.update("UPDATE books SET person_id = ? WHERE id = ?", personId, bookId);
//    }
//
//    public void unassign(int bookId) {
//        jdbcTemplate.update("UPDATE books SET person_id = null WHERE id = ?", bookId);
//    }
//}
