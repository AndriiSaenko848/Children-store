package Children.s.store.Saienko.repo;

import Children.s.store.Saienko.models.Category;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repoCategory extends CrudRepository<Category, Long> {
    // Усі базові методи (знайти всі, зберегти, видалити) вже вбудовані
}