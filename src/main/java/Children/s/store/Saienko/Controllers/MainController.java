package Children.s.store.Saienko.Controllers;

import Children.s.store.Saienko.models.Product;
import Children.s.store.Saienko.repo.repoProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @Autowired
    private repoProduct productRepository;

    @GetMapping("/")
    public String home(Model model) {
        // 4. Формування масиву обраних товарів
        Iterable<Product> favorites = productRepository.findByFavoriteTrue();

        // Передаємо масив у шаблон під назвою "favorites"
        model.addAttribute("favorites", favorites);

        return "home"; // Повертає шаблон home.html
    }
}