package com.API.CRUD;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component 
public interface ProductRepo extends JpaRepository<Products,Integer>{

    
}
