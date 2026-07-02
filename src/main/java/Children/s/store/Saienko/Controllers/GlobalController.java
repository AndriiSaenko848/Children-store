package Children.s.store.Saienko.Controllers;

import Children.s.store.Saienko.models.Category;
import Children.s.store.Saienko.models.ItemCart;
import Children.s.store.Saienko.repo.repoCategory;
import Children.s.store.Saienko.repo.repoItemCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice // Робить так, щоб ці дані були доступні на всіх сторінках сайту
public class GlobalController {

    // Підключаємо базу даних категорій
    @Autowired
    private repoCategory categoryRepository;

    // Підключаємо базу даних кошика
    @Autowired
    private repoItemCart cartRepository;


    @ModelAttribute("categories")
    public Iterable<Category> getCategories() {
        return categoryRepository.findAll();
    }

    @ModelAttribute("cartItemCount")
    public int getCartItemCount() {
        Iterable<ItemCart> cartItems = cartRepository.findAll();
        int count = 0;

        // Проходимося по кошику і додаємо кількість кожного товару
        for (ItemCart item : cartItems) {
            count += item.getQuantity();
        }

        return count;
    }
}