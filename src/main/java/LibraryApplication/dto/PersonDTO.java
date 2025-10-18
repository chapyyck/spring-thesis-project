package LibraryApplication.dto;

import jakarta.validation.constraints.*;

import java.util.List;

public class PersonDTO {
    @NotEmpty(message = "username не должен быть пустым")
    @Size(min = 2, max = 100, message = "username должен иметь от 2 до 100 символов")
    private String username;

    @NotEmpty(message = "Имя не может быть пустым")
    @Pattern(regexp = "^[А-ЯЁ][а-яё]+ [А-ЯЁ][а-яё]+ [А-ЯЁ][а-яё]+$",
            message = "Следуйте формату: Фамилия Имя Отчество")
    private String fullName;

    @Min(value = 1900, message = "Год должен быть не менее 1900")
    @Max(value = 2025, message = "Год должен быть не более 2025")
    private int bornYear;

    private List<BookDTO> books;

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getBornYear() {
        return bornYear;
    }

    public void setBornYear(int bornYear) {
        this.bornYear = bornYear;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<BookDTO> getBooks() {
        return books;
    }

    public void setBooks(List<BookDTO> books) {
        this.books = books;
    }
}