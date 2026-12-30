package com.careerlog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CareerlogApplication {

    public static void main(String[] args) {
        SpringApplication.run(CareerlogApplication.class, args);
    }
}
