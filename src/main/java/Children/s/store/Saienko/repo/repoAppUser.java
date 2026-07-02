package Children.s.store.Saienko.repo;

import Children.s.store.Saienko.models.AppUser;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface repoAppUser extends CrudRepository<AppUser, Long> {
    // Спеціальний метод для Spring Security: пошук за логіном
    Optional<AppUser> findByUsername(String username);
}