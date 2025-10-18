package LibraryApplication.services;

import LibraryApplication.dto.RegistrationDTO;
import LibraryApplication.models.Person;
import LibraryApplication.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {

    private final PersonRepository personRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public RegistrationService(PersonRepository peopleRepository, PasswordEncoder passwordEncoder) {
        this.personRepository = peopleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(RegistrationDTO registrationDTO) {
        Person person = new Person();
        person.setUsername(registrationDTO.getUsername());
        person.setPassword(passwordEncoder.encode(registrationDTO.getPassword()));
        person.setFullName(registrationDTO.getFullName());
        person.setBornYear(registrationDTO.getBornYear());
        person.setRole("ROLE_USER");

        personRepository.save(person);
    }
}
