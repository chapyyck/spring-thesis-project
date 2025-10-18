package LibraryApplication.util;

import LibraryApplication.dto.BookDTO;
import LibraryApplication.dto.PersonDTO;
import LibraryApplication.models.Book;
import LibraryApplication.models.Person;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class Converters {

    private final ModelMapper modelMapper;

    public Converters(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public PersonDTO convertToPersonDTO(Person person) {
        PersonDTO personDTO = modelMapper.map(person, PersonDTO.class);
        if (person.getBooks() != null) {
            List<BookDTO> bookDTOs = person.getBooks().stream()
                    .map(this::convertToBookDTO)
                    .collect(Collectors.toList());
            personDTO.setBooks(bookDTOs);
        }
        return personDTO;
    }

    public BookDTO convertToBookDTO(Book book) {
        BookDTO bookDTO = modelMapper.map(book, BookDTO.class);
        bookDTO.setExpired(book.isExpired());

        // Если у книги есть владелец, вписать его имя
        if (book.getOwner() != null) {
            bookDTO.setOwnerName(book.getOwner().getFullName());
        }

        return bookDTO;
    }

    public Person convertToPerson(PersonDTO personUpdateDTO) {
        return modelMapper.map(personUpdateDTO, Person.class);
    }
}
