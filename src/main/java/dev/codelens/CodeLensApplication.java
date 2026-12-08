package dev.codelens;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CodeLensApplication {
    public static void main(String[] args) {
        SpringApplication.run(CodeLensApplication.class, args);
    }
}
