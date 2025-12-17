package com.zare.user_event_streaming;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class UserEventStreamingApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserEventStreamingApplication.class, args);
	}

}
