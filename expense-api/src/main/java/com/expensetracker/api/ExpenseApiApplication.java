package com.expensetracker.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.expensetracker")
@EnableJpaRepositories(basePackages = "com.expensetracker.domain.repository")
@EntityScan(basePackages = "com.expensetracker.domain.entity")
public class ExpenseApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExpenseApiApplication.class, args);
    }
}
