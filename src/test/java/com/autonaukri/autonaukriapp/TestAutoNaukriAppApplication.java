package com.autonaukri.autonaukriapp;

import org.springframework.boot.SpringApplication;

public class TestAutoNaukriAppApplication {

	public static void main(String[] args) {
		SpringApplication.from(AutoNaukriAppApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
