package Children.s.store.Saienko.models; // Переконайтеся, що пакет вказано правильно

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Анотації валідації додаємо безпосередньо над єдиними полями
    @NotBlank(message = "Ім'я користувача не може бути порожнім")
    @Size(min = 3, max = 50, message = "Ім'я має містити від 3 до 50 символів")
    private String username;

    @NotBlank(message = "Пароль не може бути порожнім")
    @Size(min = 6, message = "Пароль має містити мінімум 6 символів")
    private String password;

    private String role;     // Роль (наприклад, "USER" або "ADMIN")

    // ---------------------------------------------------------
    // ПУНКТ 3: Конструктори сутності
    // ---------------------------------------------------------
    public AppUser() {
        // Порожній конструктор обов'язковий для бази даних
    }

    public AppUser(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // ---------------------------------------------------------
    // ПУНКТ 2: Автоматичні властивості (Getters & Setters)
    // ---------------------------------------------------------
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}