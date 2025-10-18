package LibraryApplication.controllers;

import jakarta.validation.Valid;
import LibraryApplication.dto.RegistrationDTO;
import LibraryApplication.services.RegistrationService;
import LibraryApplication.util.PersonCreateValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final PersonCreateValidator personCreateValidator;
    private final RegistrationService registrationService;

    @Autowired
    public AuthController(PersonCreateValidator personCreateValidator, RegistrationService registrationService) {
        this.personCreateValidator = personCreateValidator;
        this.registrationService = registrationService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }

    @GetMapping("/registration")
    public String registrationPage(@ModelAttribute("registration") RegistrationDTO registrationDTO) {
        return "auth/registration";
    }

    @PostMapping("/registration")
    public String registrationAction(
            @ModelAttribute("registration") @Valid RegistrationDTO registrationDTO,
            BindingResult bindingResult) {

        personCreateValidator.validate(registrationDTO, bindingResult);

        if (bindingResult.hasErrors()) {
            return "auth/registration";
        }

        registrationService.register(registrationDTO);
        return "redirect:/auth/login";
    }
}