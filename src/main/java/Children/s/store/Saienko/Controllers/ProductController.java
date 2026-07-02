package Children.s.store.Saienko.Controllers;

import Children.s.store.Saienko.models.Category;
import Children.s.store.Saienko.models.Product;
import Children.s.store.Saienko.repo.repoCategory;
import Children.s.store.Saienko.repo.repoProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class ProductController {

    @Autowired
    private repoProduct productRepository;

    @Autowired
    private repoCategory categoryRepository;


    // Всі товари
    @GetMapping("/shop")
    public String shopAll(Model model) {
        Iterable<Product> products = productRepository.findAll();
        model.addAttribute("products", products);
        model.addAttribute("title", "Всі товари");
        return "shop";
    }


    // Товари окремої категорії
    @GetMapping("/category/{id}/products")
    public String shopByCategory(@PathVariable(value = "id") long id, Model model) {
        Category category = categoryRepository.findById(id).orElseThrow();
        Iterable<Product> products = productRepository.findByCategoryId(id);

        model.addAttribute("products", products);
        model.addAttribute("title", "Товари категорії: " + category.getName());
        return "shop";
    }

    @GetMapping("/api/products/search")
    @ResponseBody
    public List<Product> searchProducts(@RequestParam("q") String query) {
        if (query == null || query.trim().isEmpty()) {
            return new java.util.ArrayList<>(); // Якщо запит порожній - повертаємо порожній список
        }
        return productRepository.findByNameContainingIgnoreCase(query);
    }

    // Детальна сторінка одного товару
    @GetMapping("/product/{id}")
    public String productDetails(@PathVariable(value = "id") long id, Model model) {
        if (!productRepository.existsById(id)) {
            return "redirect:/shop";
        }
        Product product = productRepository.findById(id).orElseThrow();
        model.addAttribute("product", product);
        return "product-details";
    }

    // ---------------------------------------------------------
    // ДОДАВАННЯ НОВОГО ТОВАРУ
    // ---------------------------------------------------------

    @GetMapping("/product/add")
    public String productAdd() {
        return "product-add"; // Відкриває HTML форму
    }

    @PostMapping("/product/add")
    public String productPostAdd(@RequestParam String name,
                                 @RequestParam String description,
                                 @RequestParam String age,
                                 @RequestParam String weight,
                                 @RequestParam String quantity,
                                 @RequestParam String hypoallergenic,
                                 @RequestParam(required = false) String imageUrl,
                                 @RequestParam Double price, // Нове поле: Ціна
                                 @RequestParam Long categoryId) { // Вибір категорії

        Category category = categoryRepository.findById(categoryId).orElseThrow();

        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setAge(age);
        product.setWeight(weight);
        product.setQuantity(quantity);
        product.setHypoallergenic(hypoallergenic);
        product.setImageUrl(imageUrl);
        product.setPrice(price);
        product.setCategory(category);

        productRepository.save(product);
        return "redirect:/shop";
    }

    // ---------------------------------------------------------
    // РЕДАГУВАННЯ ТОВАРУ
    // ---------------------------------------------------------

    @GetMapping("/product/{id}/edit")
    public String productEdit(@PathVariable(value = "id") long id, Model model) {
        if (!productRepository.existsById(id)) {
            return "redirect:/shop";
        }
        Product product = productRepository.findById(id).orElseThrow();
        model.addAttribute("product", product);
        return "product-edit"; // Відкриває форму редагування
    }

    @PostMapping("/product/{id}/edit")
    public String productUpdate(@PathVariable(value = "id") long id,
                                @RequestParam String name,
                                @RequestParam String description,
                                @RequestParam String age,
                                @RequestParam String weight,
                                @RequestParam String quantity,
                                @RequestParam String hypoallergenic,
                                @RequestParam(required = false) String imageUrl,
                                @RequestParam Double price) { // Нове поле: Ціна

        Product product = productRepository.findById(id).orElseThrow();
        product.setName(name);
        product.setDescription(description);
        product.setAge(age);
        product.setWeight(weight);
        product.setQuantity(quantity);
        product.setHypoallergenic(hypoallergenic);
        product.setImageUrl(imageUrl);
        product.setPrice(price);

        productRepository.save(product);
        return "redirect:/product/" + id;
    }

    // ---------------------------------------------------------
    // ВИДАЛЕННЯ ТОВАРУ
    // ---------------------------------------------------------

    @PostMapping("/product/{id}/remove")
    public String productDelete(@PathVariable(value = "id") long id) {
        Product product = productRepository.findById(id).orElseThrow();
        productRepository.delete(product);
        return "redirect:/shop";
    }

    @PostMapping("/product/{id}/favorite")
    public String toggleFavorite(@PathVariable(value = "id") long id) {
        Product product = productRepository.findById(id).orElseThrow();

        // Змінюємо статус на протилежний (якщо було true, стане false, і навпаки)
        product.setFavorite(!product.isFavorite());

        productRepository.save(product);
        return "redirect:/product/" + id; // Повертаємось на сторінку товару
    }
}