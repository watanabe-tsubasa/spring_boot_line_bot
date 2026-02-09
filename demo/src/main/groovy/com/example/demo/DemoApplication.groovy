package com.example.demo

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import jakarta.annotation.PostConstruct

import io.github.cdimascio.dotenv.Dotenv

@SpringBootApplication
class DemoApplication {

    @PostConstruct
    void loadEnv() {
        Dotenv dotenv = Dotenv.load()
        dotenv.entries().each { entry ->
            System.setProperty(entry.key, entry.value)
        }
    }

    static void main(String[] args) {
        SpringApplication.run(DemoApplication, args)
    }
}
