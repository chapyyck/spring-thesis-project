package LibraryApplication.dao_fully_commented;
//
//import my_first.models.Book;
//import my_first.models.Person;
//import org.springframework.jdbc.core.RowMapper;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public class BookMapperWithOwner implements RowMapper<Book> {
//
//    @Override
//    public Book mapRow(ResultSet resultSet, int i) throws SQLException {
//        Book book = new Book();
//
//        book.setId(resultSet.getInt("id"));
//        book.setTitle(resultSet.getString("title"));
//        book.setAuthor(resultSet.getString("author"));
//        book.setYear(resultSet.getInt("year"));
//
//        // Проверяем, есть ли у книги владелец
//        int ownerId = resultSet.getInt("person_id");
//        if(!resultSet.wasNull()) { // Если person_id не NULL, создаём объект Person
//            Person person = new Person();
//            person.setId(ownerId);
//            person.setFullName(resultSet.getString("full_name"));
//            book.setOwner(person);
//        }
//
//        return book;
//    }
//}