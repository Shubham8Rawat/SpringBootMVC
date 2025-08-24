package com.codeWith.Shubham.springMaven;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;


@SpringBootApplication
public class ShubhSpringDemoApplication implements CommandLineRunner{

	//we can give more
	@Autowired //auto config with the Bean we created
	DB db; //db is null as we are not using object

	public static void main(String[] args) {
		SpringApplication.run(ShubhSpringDemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception{
		//db = new ProdDB();//tightly Binded
		// so we'll use Dependency Injection instead using Beans
		System.out.println(db.getData());
	}
}



