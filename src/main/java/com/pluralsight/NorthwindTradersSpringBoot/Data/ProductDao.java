package com.pluralsight.NorthwindTradersSpringBoot.Data;

import com.pluralsight.NorthwindTradersSpringBoot.Models.Product;

import java.util.List;

public interface ProductDao {

	int addProduct(Product product);
	List<Product> getAll();

}
