package com.pluralsight.NorthwindTradersSpringBoot.Data;

import com.pluralsight.NorthwindTradersSpringBoot.Models.Product;
import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.List;

//@Component
public class MySqlProductDao implements ProductDao {

	DataSource dataSource;

	@Autowired
	public MySqlProductDao(DataSource dataSource) {
		 this.dataSource = dataSource;
	}

	@Override
	public int addProduct(Product product) {
		return 0;
	}

	@Override
	public List<Product> getAll() {



//		BasicDataSource basicDataSource = new BasicDataSource();
//
//		basicDataSource.setUrl();
//		basicDataSource.setUsername();
//		basicDataSource.setPassword();
//
//		Connection connection = basicDataSource.getConnection();

		return List.of();
	}


}
