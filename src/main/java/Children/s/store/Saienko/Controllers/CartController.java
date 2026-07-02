package Children.s.store.Saienko.Controllers;

import Children.s.store.Saienko.models.ItemCart;
import Children.s.store.Saienko.models.Product;
import Children.s.store.Saienko.repo.repoItemCart;
import Children.s.store.Saienko.repo.repoProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
public class CartController {

    @Autowired
    private repoItemCart cartRepository;

    @Autowired
    private repoProduct productRepository;

    // ВІДОБРАЖЕННЯ КОШИКА ТА РОЗРАХУНОК ВАРТОСТІ
    @GetMapping("/cart")
    public String viewCart(Model model) {
        Iterable<ItemCart> cartItems = cartRepository.findAll();
        double totalCost = 0;
        // Розрахунок загальної вартості
        for (ItemCart item : cartItems) {
            if (item.getProduct().getPrice() != null) {
                totalCost += item.getProduct().getPrice() * item.getQuantity();
            }
        }

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalCost", totalCost);
        model.addAttribute("title", "Мій кошик");
        return "cart";
    }

    @PostMapping("/cart/add/{id}")
    @Transactional
    public String addToCart(@PathVariable(value = "id") long productId,
                            @RequestParam(defaultValue = "1") int quantity) { // ДОДАЛИ ПРИЙОМ КІЛЬКОСТІ

        Product product = productRepository.findById(productId).orElseThrow();
        Optional<ItemCart> existingItem = cartRepository.findByProductId(productId);

        if (existingItem.isPresent()) {
            ItemCart item = existingItem.get();
            // Тепер додаємо не +1, а ту кількість, яку ввів користувач
            item.setQuantity(item.getQuantity() + quantity);
            cartRepository.save(item);
        } else {
            // Створюємо новий запис одразу з потрібною кількістю
            ItemCart newItem = new ItemCart(product, quantity);
            cartRepository.save(newItem);
        }
        return "redirect:/shop";
    }

    // ЗМЕНШЕННЯ КІЛЬКОСТІ (Кнопка "-")
    @PostMapping("/cart/decrease/{id}")
    @Transactional
    public String decreaseQuantity(@PathVariable(value = "id") long cartItemId) {
        ItemCart item = cartRepository.findById(cartItemId).orElseThrow();

        if (item.getQuantity() > 1) {
            // Якщо товару більше ніж 1, просто віднімаємо одиницю
            item.setQuantity(item.getQuantity() - 1);
            cartRepository.save(item);
        } else {
            // Якщо товар залишився один, натискання "-" повністю його видаляє
            cartRepository.delete(item);
        }
        return "redirect:/cart"; // Оновлюємо сторінку кошика
    }

    // ЗБІЛЬШЕННЯ КІЛЬКОСТІ (Кнопка "+")
    @PostMapping("/cart/increase/{id}")
    @Transactional
    public String increaseQuantity(@PathVariable(value = "id") long cartItemId) {
        ItemCart item = cartRepository.findById(cartItemId).orElseThrow();

        item.setQuantity(item.getQuantity() + 1);
        cartRepository.save(item);

        return "redirect:/cart"; // Оновлюємо сторінку кошика
    }

    // ВИДАЛЕННЯ ОДНОГО ЗАПИСУ
    @PostMapping("/cart/remove/{id}")
    public String removeFromCart(@PathVariable(value = "id") long cartItemId) {
        ItemCart item = cartRepository.findById(cartItemId).orElseThrow();
        cartRepository.delete(item);
        return "redirect:/cart";
    }

    // ОЧИЩЕННЯ КОШИКА
    @PostMapping("/cart/clear")
    public String clearCart() {
        cartRepository.deleteAll();
        return "redirect:/cart";
    }
}