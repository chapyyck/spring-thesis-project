package LibraryApplication.dao_fully_commented;
//
//import my_first.models.Person;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//import java.util.Optional;
//
//@Component
//public class PersonDAO {
//
//    private final JdbcTemplate jdbcTemplate;
//
//    @Autowired
//    public PersonDAO(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }
//
//    public List<Person> index() {
//        return jdbcTemplate.query("SELECT * FROM person", new PersonMapperWithoutBooks());
//    }
//
//    public Person show(int id) {
//        return jdbcTemplate.query("SELECT p.id as p_id, p.full_name, p.born_year, b.id as b_id, b.title, b.author, b.year, b.person_id FROM person p LEFT JOIN books b ON p.id = b.person_id where p.id = ?", new PersonMapperWithBooks(), id)
//                .stream().findAny().orElse(null);
//    }
//
//    public Optional<Person> show(String fullName) {
//        return jdbcTemplate.query("SELECT * FROM person WHERE full_name = ?", new PersonMapperWithoutBooks(), fullName)
//                .stream().findAny();
//    }
//
//    public void save(Person person) {
//        jdbcTemplate.update("INSERT INTO person(full_name, born_year) VALUES(?,?)", person.getFullName(), person.getBornYear());
//    }
//
//    public void update(int id, Person updatedPerson) {
//        jdbcTemplate.update("UPDATE person SET full_name=?, born_year=? WHERE id=?", updatedPerson.getFullName(), updatedPerson.getBornYear(), id);
//    }
//
//    public void delete(int id) {
//        jdbcTemplate.update("DELETE FROM person WHERE id=?", id);
//    }
//}
