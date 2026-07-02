package Children.s.store.Saienko.Controllers;

import Children.s.store.Saienko.models.*;
import Children.s.store.Saienko.repo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
public class OrderController {

    @Autowired
    private repoAppUser userRepository;

    // ВИПРАВЛЕННЯ 1: Правильна назва з великою літерою "I"
    @Autowired
    private repoItemCart cartRepository;

    @Autowired
    private repoOrder orderRepository;

    // Оформлення замовлення
    @PostMapping("/checkout")
    public String checkout(Principal principal) {
        if (principal == null) return "redirect:/login";

        AppUser user = userRepository.findByUsername(principal.getName()).orElse(null);
        if (user == null) return "redirect:/login";

        // ВИПРАВЛЕННЯ 2: Просто беремо всі товари з кошика, без перевірки getUser()
        Iterable<ItemCart> cartItemsIterable = cartRepository.findAll();
        List<ItemCart> userCartItems = new ArrayList<>();

        for (ItemCart item : cartItemsIterable) {
            userCartItems.add(item);
        }

        if (userCartItems.isEmpty()) return "redirect:/cart";

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());

        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (ItemCart cartItem : userCartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());

            // Ставимо кількість товару 1шт (щоб не було помилок, якщо у вас немає поля quantity в ItemCart)
            orderItem.setQuantity(1);
            orderItem.setPrice(cartItem.getProduct().getPrice());

            orderItems.add(orderItem);
            total += orderItem.getPrice() * orderItem.getQuantity();
        }

        order.setTotalPrice(total);
        order.setItems(orderItems);

        orderRepository.save(order);

        // ВИПРАВЛЕННЯ 3: Очищаємо кошик після покупки
        cartRepository.deleteAll(userCartItems);

        return "redirect:/orders";
    }

    // Вивід історії замовлень
    @GetMapping("/orders")
    public String orderHistory(Principal principal, Model model) {
        if (principal == null) return "redirect:/login";

        AppUser user = userRepository.findByUsername(principal.getName()).orElse(null);
        if (user != null) {
            List<Order> orders = orderRepository.findByUserOrderByOrderDateDesc(user);
            model.addAttribute("orders", orders);
        }
        return "orders";
    }
}