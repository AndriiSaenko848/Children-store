package Children.s.store.Saienko.models;

import jakarta.persistence.*;

@Entity
public class ItemCart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Зв'язок: багато записів у кошику можуть посилатися на один товар
    @ManyToOne
    private Product product;

    private int quantity; // Кількість цього товару в кошику

    // Обов'язковий порожній конструктор
    public ItemCart() {
    }

    // Конструктор з параметрами
    public ItemCart(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Автоматичні властивості (Getters & Setters)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
