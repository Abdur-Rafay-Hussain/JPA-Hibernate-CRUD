package com.API.CRUD;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Products {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;
    @Column (nullable = false)
    private String Name;
    @Column (nullable = false)
    private double price;
    public void setid(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }
    public void setName(String Name){
        this.Name = Name;
    }
    public String getName() {
        return Name;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    @Override 
    public String toString() {
        return  "id=" + id +
                ", name='" + Name + '\'' +
                ", price=" + price ;
    }
}
