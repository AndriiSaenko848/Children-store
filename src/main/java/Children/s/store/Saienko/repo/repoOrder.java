package Children.s.store.Saienko.repo;

import Children.s.store.Saienko.models.AppUser;
import Children.s.store.Saienko.models.Order;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface repoOrder extends CrudRepository<Order, Long> {
    // Шукаємо замовлення конкретного користувача і сортуємо від найновіших до найстаріших
    List<Order> findByUserOrderByOrderDateDesc(AppUser user);
}