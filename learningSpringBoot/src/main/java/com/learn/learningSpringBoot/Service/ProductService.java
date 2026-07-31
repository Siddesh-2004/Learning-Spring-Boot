package com.learn.learningSpringBoot.Service;

import com.learn.learningSpringBoot.Model.Product;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Service
public class ProductService {
    List<Product> products = List.of(
            new Product(1, "Product 1", 10.0),
            new Product(2, "Product 2", 20.0),
            new Product(3, "Product 3", 30.0)
    );

    public Product getProductById(long id){
        for(Product product:products){
            if(product.getProdId()==id){
                return product;
            }
        }
        return null;
    }

    public Product addProduct(Product newProduct){
        products.add(newProduct);
    }
}
