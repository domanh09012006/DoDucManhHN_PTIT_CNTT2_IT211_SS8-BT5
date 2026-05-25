package org.example.bt5.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class LotSizeValidator implements ConstraintValidator<LotSize, Integer> {

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null) return true; // @NotNull should handle null
        return value % 100 == 0;
    }
}

