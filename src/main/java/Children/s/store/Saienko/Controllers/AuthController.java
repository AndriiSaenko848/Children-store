package Children.s.store.Saienko.Controllers;

import Children.s.store.Saienko.models.AppUser;
import Children.s.store.Saienko.repo.repoAppUser;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private repoAppUser userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Відкриває сторінку входу
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Відкриває сторінку реєстрації
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        // Передаємо порожній об'єкт у шаблон
        model.addAttribute("user", new AppUser());
        return "register";
    }

    // Обробляє дані з форми реєстрації (Крок 4: Збереження в MySQL)
    // Обробляє дані з форми реєстрації (Крок 4: Збереження в MySQL)
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") AppUser user, BindingResult bindingResult) {

        // Якщо є помилки (наприклад, короткий пароль) - повертаємо форму назад
        if (bindingResult.hasErrors()) {
            return "register";
        }

        // Шифруємо пароль, який користувач ввів у форму
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Встановлюємо роль
        user.setRole("USER");

        // Зберігаємо готового користувача в базу
        userRepository.save(user);

        // Після успішної реєстрації перекидаємо на сторінку входу
        return "redirect:/login";
    }
}