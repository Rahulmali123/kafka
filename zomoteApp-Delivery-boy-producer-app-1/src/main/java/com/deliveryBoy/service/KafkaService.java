package com.deliveryBoy.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.deliveryBoy.config.AppConstants;

@Service
public class KafkaService {

	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;

	private Logger logger = LoggerFactory.getLogger(KafkaService.class);

	public boolean updateLocation(String location) {
		this.kafkaTemplate.send(AppConstants.LOCATION_TOPIC_NAME, location);
		return true;

//		try {
//			kafkaTemplate.send(AppConstants.LOCATION_TOPIC_NAME, location);
//			this.logger.info("Location message produced");
//			System.out.println("Location sent: " + location);
//			return true;
//		} catch (Exception e)
//		{
//			e.printStackTrace();
//			return false;
//		}
	}
}