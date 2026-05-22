package com.knightsnexus.galaxyproductapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Double price;
}

// @Entity :  means this class maps to a database.
// @Id : Primary Key
// @GeneratedValue : Auto increment id
// So when app starts now, Hibernate sees @Entity -> then creates product table