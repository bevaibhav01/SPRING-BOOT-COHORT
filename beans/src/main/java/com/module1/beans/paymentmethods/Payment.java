package com.module1.beans.paymentmethods;


import com.module1.beans.PaymentMethod;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

@Component //-->generic bean
//@Service-->business logic
//@Repository-->database access
//@Controller-->web layer
//@RestController
public class Payment implements PaymentMethod {

    @Override
    public void pay(){
        System.out.println("Payment Done");
    }
}
