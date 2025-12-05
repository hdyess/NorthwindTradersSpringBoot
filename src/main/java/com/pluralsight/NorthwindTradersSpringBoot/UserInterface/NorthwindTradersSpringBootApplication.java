package com.pluralsight.NorthwindTradersSpringBoot.UserInterface;

import com.pluralsight.NorthwindTradersSpringBoot.Data.ProductDao;
import com.pluralsight.NorthwindTradersSpringBoot.Data.SimpleProductDao;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class NorthwindTradersSpringBootApplication {

	private static ProductDao productDao = new SimpleProductDao();

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(NorthwindTradersSpringBootApplication.class, args);

		for (String beanDefinitionName : ac.getBeanDefinitionNames()) {
			System.out.println(beanDefinitionName);
		}


	}



}
