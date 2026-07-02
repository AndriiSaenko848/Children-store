package Children.s.store.Saienko.services;

import Children.s.store.Saienko.models.AppUser;
import Children.s.store.Saienko.repo.repoAppUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// ТИМЧАСОВО ЗАКОМЕНТУЙТЕ ЦЕЙ РЯДОК ДЛЯ ПУНКТУ 6 (// @Service)
@Service
public class AppUserDetailsService implements UserDetailsService {

    @Autowired
    private repoAppUser userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Шукаємо користувача в нашій базі даних
        AppUser appUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Користувача не знайдено"));

        // Перетворюємо нашого AppUser на системного User для Spring Security
        return User.builder()
                .username(appUser.getUsername())
                .password(appUser.getPassword())
                .roles(appUser.getRole())
                .build();
    }
}