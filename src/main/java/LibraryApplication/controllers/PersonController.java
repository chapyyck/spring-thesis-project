package LibraryApplication.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import LibraryApplication.dto.PersonDTO;
import LibraryApplication.models.Person;
import LibraryApplication.services.PersonService;
import LibraryApplication.util.Converters;
import LibraryApplication.util.PersonUpdateValidator;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/persons")
@EnableMethodSecurity
public class PersonController {

    private final PersonService personService;
    private final Converters converters;
    private final PersonUpdateValidator personUpdateValidator;

    public PersonController(PersonService personService, Converters converters, PersonUpdateValidator personUpdateValidator) {
        this.personService = personService;
        this.converters = converters;
        this.personUpdateValidator = personUpdateValidator;
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping()
    public String index (Model model) {

        model.addAttribute("persons", personService.findAll());

        return "persons/index";
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/{id}")
    public String show (@PathVariable("id") int id, Model model) {

        model.addAttribute("person", personService.findOneWithBooks(id));

        return "persons/personal-account";
    }

    @GetMapping("/personal-account")
    public String showMyAccount(Model model, Principal principal) {

        Person person = personService.findByUsername(principal.getName());

        model.addAttribute("person", converters.convertToPersonDTO(person));

        return "persons/personal-account";
    }

    @GetMapping("/edit")
    public String edit(Model model, Principal principal) {

        Person person = personService.findByUsername(principal.getName());

        model.addAttribute("person", converters.convertToPersonDTO(person));

        return "persons/edit";
    }

    @PatchMapping("/update")
    public String update(@ModelAttribute("person") @Valid PersonDTO personDTO,
                         BindingResult bindingResult,
                         Principal principal) {

        personUpdateValidator.validate(personDTO, bindingResult);

        if (bindingResult.hasErrors()) {
            return "persons/edit";
        }

        personService.update(personDTO, principal);

        return "redirect:/persons/personal-account";
    }

    @DeleteMapping("/delete")
    public String delete(Principal principal, HttpServletRequest request, HttpServletResponse response) {

        personService.delete(principal.getName(), request, response);

        return "redirect:/auth/login";
    }
}
