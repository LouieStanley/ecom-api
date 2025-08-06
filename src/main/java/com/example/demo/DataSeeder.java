package com.example.demo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.models.Product;
import com.example.demo.repositories.ProductRepository;

@Component
public class DataSeeder implements CommandLineRunner {
	
	@Autowired
	private ProductRepository productRepository;
	@Override
	public void run(String ...agrs) throws Exception{
		//check if the table is empty
		
		if(productRepository.count()==0) {
			//seed  demo data
			List<Product> products = Arrays.asList(
					new Product("Redmi Note 12", 189.99, "Redmi Note 12 comes with AMOLED display, 5000mAh battery and 33W fast charging", 4.3, "Mobile phones", "Mi Store", 12, 20,Arrays.asList("https://picsum.photos/200","https://picsum.photos/200")),
			        new Product("HP Pavilion x360", 729.00, "HP Pavilion x360 is a convertible touchscreen laptop with 11th Gen Intel i5 and SSD", 4.4, "Laptops", "HP World", 7, 10,Arrays.asList("https://picsum.photos/200")),
			        new Product("boAt Rockerz 450", 29.99, "boAt Rockerz 450 offers up to 15 hours playback with deep bass and ergonomic design", 4.1, "Headphones", "boAt Official", 30, 18,Arrays.asList("https://picsum.photos/200")),
			        new Product("Samsung Galaxy Tab A8", 259.00, "Samsung Galaxy Tab A8 offers immersive 10.5'' display and Dolby Atmos sound", 4.2, "Tablets", "Samsung Store", 9, 12,Arrays.asList("https://picsum.photos/200")),
					new Product ( "OPPO F21 pro 5G ",245.67,  "OPPO F21 pro 5G is a powerful device with RAM extension feature, that offers brilliant operational speed to user ",  4.5, "Mobile phones ",  "Poorvika ",  5, 15,Arrays.asList("https://picsum.photos/200"))
					);     
			productRepository.saveAll(products);
			System.out.println("Demo data seeded");
		}
	}

}
