package Children.s.store.Saienko;

import Children.s.store.Saienko.models.AppUser;
import Children.s.store.Saienko.repo.repoAppUser;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SaienkoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SaienkoApplication.class, args);
    }

    // Метод, який автоматично виконається при запуску програми
    @Bean
    public CommandLineRunner createTestUser(repoAppUser userRepository) {
        return args -> {
            // Перевіряємо, чи таблиця користувачів порожня
            if (userRepository.count() == 0) {
                // Створюємо нового користувача
                // {noop} означає, що ми поки що не шифруємо пароль, а зберігаємо як є
                AppUser admin = new AppUser("admin", "{noop}12345", "USER");
                userRepository.save(admin);

            }
        };
    }
}