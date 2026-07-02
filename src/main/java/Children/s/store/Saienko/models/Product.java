package Children.s.store.Saienko.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "products") // <--- ДОДАЙТЕ ЦЕЙ РЯДОК
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private boolean favorite;

    // Характеристики з вашого варіанту
    private String age;
    private String weight;
    private Double price;
    private String hypoallergenic;
    private String quantity; // кількість в упаковці
    @Column(length = 1000) // Робимо ліміт символів більшим, бо посилання бувають довгими
    private String imageUrl;

    // Зв'язок: Багато товарів можуть належати до однієї категорії
    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonIgnore // <--- ДОДАЙТЕ ЦЕЙ РЯДОК
    private Category category;

    public Product() {
    }

    // Геттери та Сеттери (згенеруйте їх або вставте)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getHypoallergenic() {
        return hypoallergenic;
    }

    public void setHypoallergenic(String hypoallergenic) {
        this.hypoallergenic = hypoallergenic;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }
}