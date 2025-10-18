package LibraryApplication.services;

import LibraryApplication.dto.BookDTO;
import LibraryApplication.models.Book;
import LibraryApplication.models.Person;
import LibraryApplication.repositories.BookRepository;
import LibraryApplication.util.Converters;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final PersonService personService;
    private final Converters converters;
    private final FileStorageService fileStorageService;

    @Autowired
    public BookService(BookRepository bookRepository, PersonService personService, Converters converters, FileStorageService fileStorageService) {
        this.bookRepository = bookRepository;
        this.personService = personService;
        this.converters = converters;
        this.fileStorageService = fileStorageService;
    }

    @Transactional(readOnly = true)
    public Page<BookDTO> getAllBooksDTO(int page, int itemsPerPage, String sortByYear) {
        Sort sort = "true".equals(sortByYear) ? Sort.by("year") : Sort.unsorted();

        Page<Book> bookPage = bookRepository.findAll(PageRequest.of(page, itemsPerPage, sort));

        return bookPage.map(converters::convertToBookDTO);
    }

    // Получить книгу сразу со владельцем - 1 запрос к БД.
    @Transactional(readOnly = true)
    public Book getBookById(int id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Transactional
    public void save(Book book, MultipartFile imageFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            String imagePath = fileStorageService.store(imageFile);
            book.setCoverImagePath(imagePath);
        }
        bookRepository.save(book);
    }

    @Transactional
    public void update(int id, Book updatedBook, MultipartFile newImageFile) throws IOException {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setYear(updatedBook.getYear());
        existingBook.setDescription(updatedBook.getDescription());

        if (newImageFile != null && !newImageFile.isEmpty()) {
            // Удаляет старое изображение
            fileStorageService.delete(existingBook.getCoverImagePath());

            // Сохраняет новое изображение
            String newImagePath = fileStorageService.store(newImageFile);
            existingBook.setCoverImagePath(newImagePath);
        }

        bookRepository.save(existingBook);
    }

    @Transactional
    public void deleteBookById(int id) {
        bookRepository.deleteById(id);
    }

    @Transactional
    public void assignPersonToBook(int id, String personUsername) {
        Book book = getBookById(id);
        Person person = personService.findWithoutBooks(personUsername);
        book.setOwner(person);
        book.setTakenAt(new Date());
    }

    @Transactional
    public void unAssignPersonFromBook(int id) {
        Book book = getBookById(id);
        book.setOwner(null);
        book.setTakenAt(null);
    }

    @Transactional(readOnly = true)
    public List<BookDTO> findByTitleStartingWithIgnoreCase(String title) {
        if (title == null || title.isEmpty()) {
            return Collections.emptyList();
        }

        return bookRepository.findByTitleStartingWithIgnoreCase(title)
                .stream()
                .map(converters::convertToBookDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Book findById(int id) {
        Optional<Book> book = bookRepository.findById(id);
        return book.orElse(null);
    }
}
