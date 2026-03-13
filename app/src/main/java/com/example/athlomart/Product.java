package com.example.athlomart;

import java.io.Serializable;
import java.util.Objects;

public class Product implements Serializable {

    int image;
    String name;
    String price;
    String description;
    String highlights;
    String category;
    float rating;
    int quantity = 1;

    public Product(int image, String name, String price, String category, String description, String highlights, float rating) {
        this.image = image;
        this.name = name;
        this.price = price;
        this.category = category;
        this.description = description;
        this.highlights = highlights;
        this.rating = rating;
    }

    // Default constructors for backward compatibility or simple initialization
    public Product(int image, String name, String price) {
        this(image, name, price, "General", "High quality " + name, "• Durable\n• Reliable", 4.5f);
    }

    public Product(int image, String name, String price, String category) {
        this(image, name, price, category, "High quality " + name, "• Durable\n• Reliable", 4.5f);
    }

    public Product(int image, String name, String price, String category, String description, float rating) {
        this(image, name, price, category, description, "• Premium Quality\n• Top Performance\n• Highly Durable\n• Professional Grade", rating);
    }

    public int getNumericPrice() {
        try {
            return Integer.parseInt(price.replace("₹", "").replace(",", "").trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
