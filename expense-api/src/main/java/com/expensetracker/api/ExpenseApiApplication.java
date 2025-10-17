package com.expensetracker.api;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@OpenAPIDefinition(
        info = @Info(title = "Expense Tracker API", version = "v1"),
        tags = {
                @Tag(name = "Auth", description = "Authentication APIs"),
                @Tag(name = "Category", description = "Category APIs"),
                @Tag(name = "Expense", description = "Expense APIs"),
                @Tag(name = "Budget", description = "Budget APIs")
        }
)
@SpringBootApplication(scanBasePackages = "com.expensetracker")
@EnableJpaRepositories(basePackages = "com.expensetracker.domain.repository")
@EntityScan(basePackages = "com.expensetracker.domain.entity")
public class ExpenseApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExpenseApiApplication.class, args);
    }
}
