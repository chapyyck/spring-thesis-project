package LibraryApplication.util;

import LibraryApplication.dto.PersonDTO;
import LibraryApplication.models.Person;
import LibraryApplication.services.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.util.List;

@Component
public class PersonUpdateValidator implements Validator {

    private final PersonService personService;

    @Autowired
    public PersonUpdateValidator(PersonService personService) {
        this.personService = personService;
    }

    @Override
    public boolean supports(Class<?> aClass) {
        return Person.class.equals(aClass);
    }

    @Override
    public void validate(Object target, Errors errors) {
        // PersonDTO с обновлёнными данными из формы
        PersonDTO personDTO = (PersonDTO) target;

        // Получить Principal из SecurityContext
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Person currentUser = personService.findByUsername(auth.getName());

        // Если в БД уже есть человек с fullName или username полученным из формы, его данные запишутся в existingPerson включая id
        List<Person> existingPeople = personService.findByFullNameOrUsername(personDTO.getFullName(), personDTO.getUsername());

        // таких может быть двое: совпадение по username и совпадение по fullName
        for (Person existingPerson : existingPeople) {
            if (existingPerson.getId() != (currentUser.getId())) { // редактирует найденный пользователь или нет
                // если совпал чужой fullName
                if (existingPerson.getFullName().equals(personDTO.getFullName())) {
                    errors.rejectValue("fullName", "", "Такое ФИО уже зарегистрировано");
                }
                // если совпал чужой username
                if (existingPerson.getUsername().equals(personDTO.getUsername())) {
                    errors.rejectValue("username", "", "Этот Username уже занят");
                }
            }
        }
    }
}
