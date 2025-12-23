package com.kaio.crud.product;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product,Long> {
    //This code create a repository for Product entity with Long as ID type
}
