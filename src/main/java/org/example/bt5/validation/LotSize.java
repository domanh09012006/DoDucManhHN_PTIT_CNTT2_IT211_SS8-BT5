package org.example.bt5.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = LotSizeValidator.class)
@Documented
public @interface LotSize {
    String message() default "quantity must be a multiple of 100";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

