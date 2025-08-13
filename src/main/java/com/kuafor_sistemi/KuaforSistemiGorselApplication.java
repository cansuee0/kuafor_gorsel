package com.kuafor_sistemi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;



@EntityScan(basePackages = "model")
@ComponentScan(basePackages = {"model","repository","controller","service"})
@EnableJpaRepositories(basePackages = "repository")
@SpringBootApplication
public class KuaforSistemiGorselApplication {

	public static void main(String[] args) {
		SpringApplication.run(KuaforSistemiGorselApplication.class, args);
	}

}
