package com.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class ZomoteAppDeliveryUserConsumerApp2Application {

	public static void main(String[] args) {
		SpringApplication.run(ZomoteAppDeliveryUserConsumerApp2Application.class, args);
	}

}
