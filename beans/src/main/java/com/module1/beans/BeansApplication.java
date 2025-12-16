package com.module1.beans;

import com.module1.beans.paymentmethods.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BeansApplication implements CommandLineRunner {

	private final PaymentMethod pay;

	public BeansApplication(PaymentMethod pay) {
		this.pay = pay;
	}

	public static void main(String[] args) {
		SpringApplication.run(BeansApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		pay.pay();     // correct way to execute after DI is done
	}


}
