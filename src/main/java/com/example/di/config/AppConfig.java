package com.example.di.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
@ComponentScan("com.example.di")
public class AppConfig {

    // @Bean: for classes we cannot annotate (here, a JDK class)
    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}
