package com.learn.learningSpringBoot.Service;

import com.learn.learningSpringBoot.Model.Product;
import com.learn.learningSpringBoot.Repository.ProductRepo;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Service
public class ProductService {
    @Autowired
    ProductRepo productRepo;

    public List<Product> getProducts(){
        return productRepo.findAll();
    }
    public Product getProductById(int id){
        return productRepo.findById(id).orElse(null);
    }

    public void  addProduct(Product newProduct){
        productRepo.save(newProduct);
    }
}
