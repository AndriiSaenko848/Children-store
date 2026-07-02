package Children.s.store.Saienko.repo;

import Children.s.store.Saienko.models.ItemCart;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface repoItemCart extends CrudRepository<ItemCart, Long> {
    // Метод для пошуку запису в кошику за ID товару
    Optional<ItemCart> findByProductId(Long productId);
}