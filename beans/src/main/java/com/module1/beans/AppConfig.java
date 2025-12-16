package com.module1.beans;


import com.module1.beans.paymentmethods.Payment;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AppConfig {

    @Bean
    @Primary
    Payment paymentService(){
        return new Payment();
    }
}
