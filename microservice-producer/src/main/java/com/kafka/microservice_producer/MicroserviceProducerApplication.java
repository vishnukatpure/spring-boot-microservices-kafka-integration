package com.kafka.microservice_producer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.resilience.annotation.EnableResilientMethods;

import com.kafka.microservice_producer.api_rate_limit.ApiRateLimitProperties;

@SpringBootApplication
@EnableCaching
@EnableResilientMethods
@EnableConfigurationProperties(ApiRateLimitProperties.class)
public class MicroserviceProducerApplication {

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(MicroserviceProducerApplication.class);

		// Record startup steps similar to start server in DEBUG mode.
		app.setApplicationStartup(new BufferingApplicationStartup(2048));

		app.run(args);
	}

}
