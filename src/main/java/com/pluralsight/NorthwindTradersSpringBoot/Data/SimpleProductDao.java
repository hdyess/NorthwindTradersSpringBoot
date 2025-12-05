package com.pluralsight.NorthwindTradersSpringBoot.Data;

import com.pluralsight.NorthwindTradersSpringBoot.Models.Product;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class SimpleProductDao implements ProductDao {

	List<Product> products = new ArrayList<>();
	int counter = 1;

	public SimpleProductDao() {
		addProduct(new Product(1, "Apple", "fruit", 1.99f));
		addProduct(new Product(2, "Blueberries", "fruit", 2.99f));
		addProduct(new Product(3, "Banana", "fruit", 0.99f));
		addProduct(new Product(4, "Beef", "meat", 9.99f));
	}


	@Override
	public int addProduct(Product product) {
		product.setProductId(counter);
		products.add(product);
		return counter++;
	}

	@Override
	public List<Product> getAll() {
		return products;
	}


} // SimpleProductDao
