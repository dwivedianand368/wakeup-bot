package com.wakeup.wakeup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WakeupApplication {

	public static void main(String[] args) {
		SpringApplication.run(WakeupApplication.class, args);
	}

}
