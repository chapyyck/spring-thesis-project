package LibraryApplication.dto;

import jakarta.validation.constraints.*;

public class RegistrationDTO {
    @NotEmpty(message = "Username не может быть пустым")
    @Size(min = 2, max = 100, message = "Username должен быть от 2 до 100 символов")
    private String username;

    private String password;

    @NotEmpty(message = "ФИО не может быть пустым")
    @Pattern(regexp = "^[А-ЯЁ][а-яё]+ [А-ЯЁ][а-яё]+ [А-ЯЁ][а-яё]+$",
            message = "Формат: Фамилия Имя Отчество")
    private String fullName;

    @Min(value = 1900, message = "Год рождения должен быть не ранее 1900")
    @Max(value = 2025, message = "Год рождения должен быть не позднее 2025")
    private int bornYear;

    // Геттеры и сеттеры
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public int getBornYear() { return bornYear; }
    public void setBornYear(int bornYear) { this.bornYear = bornYear; }
}