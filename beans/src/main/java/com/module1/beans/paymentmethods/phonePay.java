package com.module1.beans.paymentmethods;

import com.module1.beans.PaymentMethod;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class phonePay implements PaymentMethod {
    @Override
    public void pay() {
        System.out.println("Phone pay paying...");
    }
}
