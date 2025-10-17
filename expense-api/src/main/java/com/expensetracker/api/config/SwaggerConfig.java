package com.expensetracker.api.config;

import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.Paths;
import io.swagger.v3.oas.models.PathItem;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenApiCustomizer sortOperationsAlphabetically() {
        return openApi -> {
            Paths paths = openApi.getPaths();
            Paths sortedPaths = new Paths();

            paths.forEach((path, pathItem) -> {
                PathItem sortedItem = new PathItem();

                if (pathItem.getGet() != null) sortedItem.setGet(pathItem.getGet());
                if (pathItem.getPost() != null) sortedItem.setPost(pathItem.getPost());
                if (pathItem.getPut() != null) sortedItem.setPut(pathItem.getPut());
                if (pathItem.getDelete() != null) sortedItem.setDelete(pathItem.getDelete());

                sortedPaths.addPathItem(path, sortedItem);
            });

            openApi.setPaths(sortedPaths);
        };
    }
}

