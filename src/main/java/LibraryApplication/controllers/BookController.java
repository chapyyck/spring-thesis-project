package LibraryApplication.controllers;

import jakarta.validation.Valid;
import LibraryApplication.dto.BookDTO;
import LibraryApplication.models.Book;
import LibraryApplication.services.BookService;
import LibraryApplication.services.PersonService;
import LibraryApplication.util.Converters;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/books")
@EnableMethodSecurity
public class BookController {

    private final BookService bookService;
    private final PersonService personService;
    private final Converters converters;

    @Autowired
    public BookController(BookService bookService, PersonService personService, Converters converters) {
        this.bookService = bookService;
        this.personService = personService;
        this.converters = converters;
    }

    @GetMapping()
    public String index (@RequestParam(defaultValue = "1") int page,
                         @RequestParam(defaultValue = "6") int itemsPerPage,
                         @RequestParam(defaultValue = "false") String sortByYear,
                         Model model) {

        Page<BookDTO> bookPage = bookService.getAllBooksDTO(page - 1, itemsPerPage, sortByYear);

        model.addAttribute("books", bookPage.getContent());
        model.addAttribute("page", page);
        model.addAttribute("itemsPerPage", itemsPerPage);
        model.addAttribute("sortByYear", sortByYear);
        model.addAttribute("totalPages", bookPage.getTotalPages());

        return "books/index";
    }

    @GetMapping("/{id}")
    public String show (Model model, @PathVariable int id) {

        BookDTO bookDTO = converters.convertToBookDTO(bookService.getBookById(id));
        
        model.addAttribute("book", bookDTO);
        
        if (bookDTO.getOwnerName() == null) {
            model.addAttribute("persons", personService.getAllPersonDTO());
        }

        return "books/show";
    }

    @GetMapping("/search")
    public String search (@RequestParam(value = "request", required = false) String query, Model model) {

        List<BookDTO> books = bookService.findByTitleStartingWithIgnoreCase(query);

        model.addAttribute("books", books);

        return "books/search";
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/new")
    public String create (@ModelAttribute("book") Book book) {

        return "books/new";
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping
    public String save(@ModelAttribute("book") @Valid Book book,
                       BindingResult bindingResult,
                       @RequestParam("coverImage") MultipartFile coverImage) throws IOException {

        if (bindingResult.hasErrors()) {
            return "books/new";
        }

        bookService.save(book, coverImage);
        return "redirect:/books";
    }


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("/{id}")
    public String delete (@PathVariable int id) {

        bookService.deleteBookById(id);

        return "redirect:/books";
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/{id}/edit")
    public String editForm (Model model, @PathVariable int id) {

        model.addAttribute("book", bookService.getBookById(id));

        return "books/edit";
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/{id}")
    public String update(@ModelAttribute("book") @Valid Book book,
                         BindingResult bindingResult,
                         @PathVariable int id,
                         @RequestParam(value = "coverImage", required = false) MultipartFile file) throws IOException {

        if (bindingResult.hasErrors()) {
            book.setCoverImagePath(bookService.findById(id).getCoverImagePath()); // чтоб подставить путь к обложке
            return "books/edit";
        }

        bookService.update(id, book, file);
        return "redirect:/books";
    }


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/{id}/assign")
    public String assign(@PathVariable int id, @RequestParam("personUsername") String personUsername) {
        bookService.assignPersonToBook(id, personUsername);
        return "redirect:/books";
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping("/{id}/unassign")
    public String unassign(@PathVariable int id) {
        bookService.unAssignPersonFromBook(id);
        return "redirect:/books";
    }
}
