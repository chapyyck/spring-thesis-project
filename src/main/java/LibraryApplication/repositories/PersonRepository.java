package LibraryApplication.repositories;

import LibraryApplication.models.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer> {
    Optional<Person> findByUsername(String username);

    // LEFT JOIN FETCH, чтобы вернуть владельца с книгами
    @Query("SELECT p FROM Person p LEFT JOIN FETCH p.books WHERE p.id = :id")
    Optional<Person> findByIdWithBooks(@Param("id") int id);

    @Query("SELECT p FROM Person p WHERE p.fullName = :fullName OR p.username = :username")
    List<Person> findByFullNameOrUsername(@Param("fullName") String fullName, @Param("username") String username);

    @Modifying
    @Query("DELETE FROM Person p WHERE p.username = :username")
    void deleteByUsername(@Param("username") String username);
}
