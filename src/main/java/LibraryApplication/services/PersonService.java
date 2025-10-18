package LibraryApplication.services;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import LibraryApplication.dto.PersonDTO;
import LibraryApplication.models.Book;
import LibraryApplication.models.Person;
import LibraryApplication.repositories.PersonRepository;
import LibraryApplication.util.Converters;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.Principal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PersonService {

    public final PersonRepository personRepository;
    public final Converters converters;
    private final UserDetailsService userDetailsService;

    @Autowired
    public PersonService(PersonRepository personRepository, Converters converters, UserDetailsService userDetailsService) {
        this.personRepository = personRepository;
        this.converters = converters;
        this.userDetailsService = userDetailsService;
    }

    @Transactional(readOnly = true)
    public List<Person> findAll() {
        return personRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Person findWithoutBooks(String username){
        Optional<Person> person = personRepository.findByUsername(username);
        return person.orElse(null);
    }

    @Transactional(readOnly = true)
    public Person findOneWithBooks(int id){

        Person person = personRepository.findByIdWithBooks(id).orElse(null);

        for(Book book : person.getBooks()){
            LocalDate takenAt = book.getTakenAt().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            book.setExpired(takenAt.isBefore(LocalDate.now().minusDays(10)));
        }

        return person;
    }

    @Transactional(readOnly = true)
    public Person findByUsername(String username) {
        return personRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
    }

    @Transactional(readOnly = true)
    public List<Person> findByFullNameOrUsername(String fullName, String username) {
        return personRepository.findByFullNameOrUsername(fullName, username);
    }

    @Transactional
    public void update(PersonDTO personDTO, Principal principal) {

        Person person = findByUsername(principal.getName());
        person.setUsername(personDTO.getUsername());
        person.setFullName(personDTO.getFullName());
        person.setBornYear(personDTO.getBornYear());

        personRepository.save(person);

        refreshAuthentication(person.getUsername());
    }

    // TODO Куда-нибудь спрятать или оставить тут
    private void refreshAuthentication(String username) {
        UserDetails updatedUserDetails = userDetailsService.loadUserByUsername(username);
        Authentication newAuthentication = new UsernamePasswordAuthenticationToken(
                updatedUserDetails,
                updatedUserDetails.getPassword(),
                updatedUserDetails.getAuthorities()
        );
        SecurityContextHolder.getContext().setAuthentication(newAuthentication);
    }


    @Transactional
    public void delete(String username, HttpServletRequest request, HttpServletResponse response) {
        // Удалить пользователя из базы данных
        personRepository.deleteByUsername(username);

        // Порвать сессию, как при обычном logout
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            new SecurityContextLogoutHandler().logout(request, response, auth);
        }
    }

    public List<PersonDTO> getAllPersonDTO() {
        List<Person> persons = personRepository.findAll();
        return persons.stream()
                .map(converters::convertToPersonDTO)
                .collect(Collectors.toList());
    }
}
