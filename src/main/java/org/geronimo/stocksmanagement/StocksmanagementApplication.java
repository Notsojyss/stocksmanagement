package org.geronimo.stocksmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StocksmanagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(StocksmanagementApplication.class, args);
        System.out.println("Hello World");
    }

}
