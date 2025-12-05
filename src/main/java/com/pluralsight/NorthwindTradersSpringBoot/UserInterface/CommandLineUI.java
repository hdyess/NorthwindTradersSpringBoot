package com.pluralsight.NorthwindTradersSpringBoot.UserInterface;

import com.pluralsight.NorthwindTradersSpringBoot.Models.Product;
import com.pluralsight.NorthwindTradersSpringBoot.Data.ProductDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CommandLineUI implements CommandLineRunner {

	private ProductDao productDao;

	@Autowired
	public CommandLineUI(ProductDao productDao) {
		this.productDao = productDao;
	}


	@Override
	public void run(String... args) throws Exception {
		System.out.println("Hello world from CommandLineUI.run");

		String prompt = """
				Please make a choice:
				1) List products
				2) Add product
				0) Exit""";

		while (true) {
			int choice = ConsoleHelper.promptForInt(prompt);

			switch (choice) {
				case 1:
					System.out.println("List products:");
					ConsoleHelper.promptForString("");
					break;
				case 2:
					System.out.println("Add product:");
					ConsoleHelper.promptForString(" ");
					break;
				case 0:
					System.out.println("Exiting...");
					System.out.println("Choice 0");
					break;
			}

			if (choice == 0) {
				break;
			}
		}
	}

	private void doAddProduct() {
		String productName = ConsoleHelper.promptForString("Please enter a product name:");
		String productCategory = ConsoleHelper.promptForString("Please enter the category:");
		double productPrice = ConsoleHelper.promptForDouble("Please enter the price:");
		Product product = new Product(0, productName, productCategory, productPrice);
		productDao.addProduct(product);
	}

	private void doListProducts() {
		List<Product> products = productDao.getAll();
		for(Product p : products) {
			System.out.println(p);
		}
	}


}
