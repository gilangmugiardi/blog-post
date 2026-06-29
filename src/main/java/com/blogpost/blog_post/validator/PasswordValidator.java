package com.blogpost.blog_post.validator;

import com.blogpost.blog_post.annotation.ValidPassword;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<ValidPassword, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        return value.length() >= 8 && value.chars().anyMatch(Character::isUpperCase) && value.matches(".*[^a-zA-Z0-9].*");
    }

}
