package Children.s.store.Saienko.repo;

import Children.s.store.Saienko.models.Product;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface repoProduct extends CrudRepository<Product, Long> {

    // 1. Метод для пошуку за категорією (той самий, що загубився)
    Iterable<Product> findByCategoryId(Long id);

    // 2. Метод для Хітів продажів
    List<Product> findByFavoriteTrue();

    // 3. Новий метод для живого пошуку Vue.js
    List<Product> findByNameContainingIgnoreCase(String name);

}