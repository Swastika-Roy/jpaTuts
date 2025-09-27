package com.codingshuttle.jpa.Tutorial.jpaTuts;

import com.codingshuttle.jpa.Tutorial.jpaTuts.enities.ProductEntity;
import com.codingshuttle.jpa.Tutorial.jpaTuts.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class JpaTutorialApplicationTests {

	@Autowired
	public ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testRepository(){
		ProductEntity productEntity = new ProductEntity("Muri","Puffed_Rice",500,12);
		ProductEntity savedProductEntity = productRepository.save(productEntity);
		System.out.println(savedProductEntity);
	}
//    @Test
//	void getRepository(){
//	List<ProductEntity> entities = productRepository.findBycreatedATAfter(
//			LocalDateTime.of(2024,1,1,0,0,0));
//	System.out.println(entities);
//}

//    @Test
//	void getRepository(){
//		List<ProductEntity> entities = productRepository.findAll();
//		System.out.println(entities);
//	}

//	@Test
//	void getRepository(){
//		List<ProductEntity> entities = productRepository.findByTitle("Puffed_Rice");
//		System.out.println(entities);
//	}

//	@Test
//	void getRepository(){
//		List<ProductEntity> entities =
//				productRepository.findByQuantityAndPrice(12,500);
//		System.out.println(entities);
//	}

//	@Test
//	void getRepository(){
//		List<ProductEntity> entities =
//				productRepository.findByQuantityGreaterThanAndPriceLessThan(10,50);
//		System.out.println(entities);
//	}

//	@Test
//	void getRepository(){
//		List<ProductEntity> entities =
//				productRepository.findByQuantityGreaterThanOrPriceLessThan(10,50);
//		System.out.println(entities);
//	}

//	@Test
//	void getRepository(){
//		List<ProductEntity> entities =
//				productRepository.findByTitleLike("%ffed%");
//		System.out.println(entities);
//	}

//	@Test
//	void getRepository(){
//		List<ProductEntity> entities =
//				productRepository.findByTitleContaining("ffed");
//		System.out.println(entities);
//	}

//	@Test
//	void getRepository(){
//		List<ProductEntity> entities =
//				productRepository.findByTitleContainingIgnoreCase("ffed");
//		System.out.println(entities);
//	}

	@Test
	void getRepository(){
		List<ProductEntity> entities =
				productRepository.findByTitleContainingIgnoreCase("bac",null);
		System.out.println(entities);
	}

	@Test
	void getSingleFromRepository(){
		Optional<ProductEntity> productEntity = productRepository.findByTitleAndPrice
				("biscuit",12);
		productEntity.ifPresent(System.out::println);
	}
}
