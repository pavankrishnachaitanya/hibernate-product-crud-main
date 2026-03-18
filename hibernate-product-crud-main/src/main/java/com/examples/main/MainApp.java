package com.examples.main;

import com.examples.dao.ProductDAO;
import com.examples.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product("Laptop","Gaming Laptop",90000,5);
        Product p2 = new Product("Mobile","Android Phone",20000,10);
        Product p3 = new Product("Headphones","Wireless",3000,25);

        dao.saveProduct(p1);
        dao.saveProduct(p2);
        dao.saveProduct(p3);

        System.out.println("Products inserted");

        Product product = dao.getProduct(1L);
        System.out.println(product.getName());

        dao.updateProduct(1L,85000,4);

        dao.deleteProduct(3L);
    }
}