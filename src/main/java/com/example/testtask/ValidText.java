package com.example.testtask;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidTextValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidText {
    String message() default "Text must be at least 3 characters and contain at least one letter";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}