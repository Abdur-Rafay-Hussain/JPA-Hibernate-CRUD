package com.API.CRUD;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController 
public class HomeController {
    @Autowired 
    private ServiceController serviceController;
    @RequestMapping ("/") 
    public String Home() {
        return "WelCome To My Website!!";
    }
    @PostMapping ("/Create")
    public String CreateProduct(@RequestBody Products products) {
        serviceController.addProduct(products);
        return "Successfully added.";
    }
    @RequestMapping ("/Product")
    public List<Products> Products() {
        return serviceController.allproducts();
    }
    @RequestMapping ("/Product/{prodid}")
    public Products ProductbyId(@PathVariable int prodid) {
        return serviceController.ById(prodid);
    }
    @PutMapping ("/Update") 
    public String update(@RequestBody Products product) {
        serviceController.update(product);
        return "Successfully Updated.";
    }
    @DeleteMapping ("/Delete/{prodId}")
    public String Delete(@PathVariable int prodId){
        serviceController.del(prodId);
        return "Deleted Successfully.";
    }

}
