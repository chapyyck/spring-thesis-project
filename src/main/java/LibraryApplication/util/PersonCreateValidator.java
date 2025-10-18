package LibraryApplication.util;

import LibraryApplication.dto.RegistrationDTO;
import LibraryApplication.models.Person;
import LibraryApplication.services.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.util.List;

@Component
public class PersonCreateValidator implements Validator {

    private final PersonService personService;

    @Autowired
    public PersonCreateValidator(PersonService personService) {
        this.personService = personService;
    }

    @Override
    public boolean supports(Class<?> aClass) {
        return Person.class.equals(aClass);
    }

    @Override
    public void validate(Object target, Errors errors) {
        // person с данными из формы
        RegistrationDTO person = (RegistrationDTO) target;

        // Если в БД уже есть человек с fullName/username полученным из формы
        List<Person> existingPeople = personService.findByFullNameOrUsername(person.getFullName(), person.getUsername());

        for (Person existingPerson : existingPeople) {
            if (existingPerson.getFullName().equals(person.getFullName())) {
                errors.rejectValue("fullName", "", "Такое ФИО уже зарегистрировано");
            }
            if (existingPerson.getUsername().equals(person.getUsername())) {
                errors.rejectValue("username", "", "Этот Username уже занят");
            }
        }
    }
}
