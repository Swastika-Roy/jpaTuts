package com.codingshuttle.jpa.Tutorial.jpaTuts.repositories;

import com.codingshuttle.jpa.Tutorial.jpaTuts.enities.ProductEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
   List<ProductEntity> findBycreatedATAfter(LocalDateTime O);


   List<ProductEntity> findByTitle(String title);

   List<ProductEntity> findByQuantityAndPrice(int quantity, int price);

   List<ProductEntity> findByQuantityGreaterThanAndPriceLessThan(int quantity, int price);

   List<ProductEntity> findByQuantityGreaterThanOrPriceLessThan(int quantity, int price);

   List<ProductEntity> findByTitleLike(String title);

   List<ProductEntity> findByTitleContaining(String title);

   List<ProductEntity> findByTitleContainingIgnoreCase(String title);

   List<ProductEntity> findByTitleContainingIgnoreCase(String title,Pageable pageable);

   Optional<ProductEntity> findByTitleAndPrice(String title, int price);

   List<ProductEntity> findByTitleOrderByPrice(String title);

   List<ProductEntity> findByOrderByPrice();

   List<ProductEntity> findBy(Sort sort);

   List<ProductEntity> findByTitle(String Title, Pageable pageable);
}


