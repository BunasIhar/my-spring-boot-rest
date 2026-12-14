package org.example.myspringbootrest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class MySpringBootRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(MySpringBootRestApplication.class, args);
    }
}