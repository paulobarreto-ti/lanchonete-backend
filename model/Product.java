package br.edu.lanchonete.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;

@Document(collection = "products")
public class Product {

    @Id
    private String id; // O MongoDB usa Strings (como ObjectIds) para chaves primárias
    private String name;
    private String description;
    private BigDecimal price; // BigDecimal é o tipo ideal e seguro para trabalhar com dinheiro
    private ProductCategory category;
    private boolean available;

    // Construtor obrigatório para o Spring Framework
    public Product() {}

    // Construtor completo para facilitar a criação de objetos
    public Product(String id, String name, String description, BigDecimal price, ProductCategory category, boolean available) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.available = available;
    }

    // Métodos Getters e Setters (padrão Java para encapsulamento)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public ProductCategory getCategory() { return category; }
    public void setCategory(ProductCategory category) { this.category = category; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
