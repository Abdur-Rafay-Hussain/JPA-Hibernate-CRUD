package com.API.CRUD;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component 
public class ServiceController {
    @Autowired 
    private ProductRepo repo;
    public void addProduct(Products product) {
        repo.save(product);
    }
    public List<Products> allproducts() {
        return repo.findAll();
    }
    public Products ById(int prodid) {
        return repo.findById(prodid).orElse(null);
    }
    public void update(Products product) {
        repo.save(product);
    }
    public void del(int prodId){
        repo.deleteById(prodId);
    }
}
