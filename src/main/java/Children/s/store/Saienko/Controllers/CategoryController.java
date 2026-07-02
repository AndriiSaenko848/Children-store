package Children.s.store.Saienko.Controllers;

import Children.s.store.Saienko.models.Category;
import Children.s.store.Saienko.repo.repoCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CategoryController {

    @Autowired
    private repoCategory categoryRepository;

    @GetMapping("/blog")
    public String showBlog(Model model) {
        Iterable<Category> categories = categoryRepository.findAll();
        model.addAttribute("categories", categories);
        return "blog";
    }

    // Метод для виводу детальної інформації про категорію
    @GetMapping("/blog/{id}")
    public String categoryDetails(@PathVariable(value = "id") long id, Model model) {
        if (!categoryRepository.existsById(id)) {
            return "redirect:/blog";
        }
        Category category = categoryRepository.findById(id).orElseThrow();
        model.addAttribute("category", category);
        return "category-details";
    }

    // Метод для виводу сторінки редагування
    @GetMapping("/blog/{id}/edit")
    public String categoryEdit(@PathVariable(value = "id") long id, Model model) {
        if (!categoryRepository.existsById(id)) {
            return "redirect:/blog";
        }
        Category category = categoryRepository.findById(id).orElseThrow();
        model.addAttribute("category", category);
        return "category-edit";
    }

    // Метод для збереження відредагованої категорії
    @PostMapping("/blog/{id}/edit")
    public String categoryUpdate(@PathVariable(value = "id") long id, @RequestParam String name) {
        Category category = categoryRepository.findById(id).orElseThrow();
        category.setName(name);
        categoryRepository.save(category);
        return "redirect:/blog";
    }

    // Метод для видалення категорії
    @PostMapping("/blog/{id}/remove")
    public String categoryDelete(@PathVariable(value = "id") long id) {
        Category category = categoryRepository.findById(id).orElseThrow();
        categoryRepository.delete(category);
        return "redirect:/blog";
    }
}