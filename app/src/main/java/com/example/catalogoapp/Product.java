package com.example.catalogoapp;

public class Product {
    private String name;
    private String description;
    private int imageResourceId; // Optional, using int for drawable resource
    private double price;

    public static final Product[] electronics = {
            new Product("Smartphone XR", "Último modelo con pantalla OLED de 6.1 pulgadas y cámara dual.", 499.99),
            new Product("Laptop Pro", "Portátil para desarrolladores con 16GB RAM y 512GB SSD.", 1299.99),
            new Product("Auriculares Inalámbricos", "Auriculares con cancelación de ruido activa.", 150.00)
    };

    public static final Product[] clothing = {
            new Product("Camiseta de Algodón", "Camiseta 100% algodón, varios colores disponibles.", 15.99),
            new Product("Pantalón Vaquero", "Jeans de corte clásico y gran durabilidad.", 45.50),
            new Product("Zapatos de Vestir", "Zapatos elegantes de cuero auténtico.", 89.99)
    };

    public static final Product[] home = {
            new Product("Lámpara de Mesa", "Lámpara LED con intensidad regulable.", 25.00),
            new Product("Sofá de 3 Plazas", "Sofá minimalista y cómodo para el salón.", 299.00),
            new Product("Cafetera Express", "Prepara el mejor café espresso en casa.", 80.50)
    };

    // Constructor without image
    private Product(String name, String description, double price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        // Esto es lo que usará el ArrayAdapter por defecto para mostrar en el ListView
        return this.name;
    }
}
