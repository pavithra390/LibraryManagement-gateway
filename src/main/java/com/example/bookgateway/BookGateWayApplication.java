package com.example.bookgateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class BookGateWayApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookGateWayApplication.class, args);
    }

}
//http://localhost:1111/consumer/gettingBook/5
//http://localhost:1111/consumer/deleteBook/5