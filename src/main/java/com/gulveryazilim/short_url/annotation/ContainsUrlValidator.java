package com.gulveryazilim.short_url.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class ContainsUrlValidator implements ConstraintValidator<ContainsUrl, String> {

    private static final String URL_REGEX = ".*(https?|ftp|file)://[-a-zA-Z0-9+&@#/%?=~_|!:,.;]*[-a-zA-Z0-9+&@#/%=~_|].*";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true;
        }

        return Pattern.compile(URL_REGEX, Pattern.CASE_INSENSITIVE)
                .matcher(value)
                .matches();
    }
}
