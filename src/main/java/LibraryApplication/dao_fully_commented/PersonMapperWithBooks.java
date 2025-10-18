package LibraryApplication.dao_fully_commented;
//
//import my_first.models.Book;
//import my_first.models.Person;
//import org.springframework.jdbc.core.RowMapper;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//public class PersonMapperWithBooks implements RowMapper<Person> {
//
//    @Override
//    public Person mapRow(ResultSet resultSet, int i) throws SQLException {
//        Person person = new Person();
//
//        person.setId(resultSet.getInt("p_id"));
//        person.setFullName(resultSet.getString("full_name"));
//        person.setBornYear(resultSet.getInt("born_year"));
//
//        List<Book> books = new ArrayList<>();
//
//        if(person.getId() == resultSet.getInt("person_id")) {
//            do {
//                 Book book = new Book();
//                 book.setId(resultSet.getInt("b_id"));
//                 book.setTitle(resultSet.getString("title"));
//                 book.setAuthor(resultSet.getString("author"));
//                 book.setYear(resultSet.getInt("year"));
//                 books.add(book);
//               } while(resultSet.next());
//        }
//
//        // Если книги есть, присваиваем их
//        if (!books.isEmpty()) {
//            person.setBooks(books);
//        }
//
//        return person;
//    }
//}