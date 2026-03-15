package com.example.demo_trab_backend_uninter.config;

import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JpaConfig {
    @Bean
    public HibernatePropertiesCustomizer hibernateDialectCustomizer() {
        return hibernateProperties ->
                hibernateProperties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
    }
}
