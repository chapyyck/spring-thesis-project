package LibraryApplication.repositories;

import LibraryApplication.models.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    @EntityGraph(attributePaths = {"owner"})
    Optional<Book> findById(int id);

    Page<Book> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"owner"})
    List<Book> findByTitleStartingWithIgnoreCase(String title);
}
