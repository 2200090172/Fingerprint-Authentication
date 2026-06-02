package com.klef.jfsd.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FingerprintAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(FingerprintAuthApplication.class, args);
		System.out.println("FingerPrint- AUTH");
	}

}
