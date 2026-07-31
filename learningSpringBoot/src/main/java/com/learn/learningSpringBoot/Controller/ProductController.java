package com.learn.learningSpringBoot.Controller;

import com.learn.learningSpringBoot.Model.Product;
import com.learn.learningSpringBoot.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductService productService;

    @RequestMapping("/products/{id}")
    public Product getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }

    @RequestMapping("/products")
    public List<Product> getProducts() {
        return productService.getProducts();
    }


    @PostMapping("/products")
    public String addProduct(@RequestBody Product newProduct) {
        productService.addProduct(newProduct);
        return "Product added successfully";
    }




}
