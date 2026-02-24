package com.example.spring.config;

import com.example.spring.repositories.MeasurementRepository;
import com.example.spring.services.MeasurementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

@Configuration
@ComponentScan(basePackages = "com.example.spring")
@PropertySource("classpath:application.properties")
public class AppConfiguration {
    @Bean
    public PropertySourcesPlaceholderConfigurer configure(){
        return new PropertySourcesPlaceholderConfigurer();
    }

    @Autowired
    private MeasurementRepository repository;

    public MeasurementRepository createMeasurementRepository(){
        return new MeasurementRepository();
    }

    @Bean
    public MeasurementService service(){
        MeasurementService service = new MeasurementService();
        service.setMeasurementRepository(repository);
        return service;
    }
}
