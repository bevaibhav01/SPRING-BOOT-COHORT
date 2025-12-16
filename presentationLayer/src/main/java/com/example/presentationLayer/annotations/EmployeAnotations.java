package com.example.presentationLayer.annotations;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD,ElementType.PARAMETER})
@Constraint(validatedBy = {RoleValidator.class})
public @interface EmployeAnotations {

    String message() default "role can be user or admin";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};


}
