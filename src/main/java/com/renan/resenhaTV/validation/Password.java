package com.renan.resenhaTV.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.constraints.Pattern;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {})
@Pattern(regexp = "^(?=.*[A-Z])(?=.*[0-9]).{8,20}$")
public @interface Password {

    String message() default "A senha deve ter entre 8 e 20 caracteres, contendo pelo menos uma letra maiúscula e um número.";

    Class<?>[] groups() default{};
    Class<? extends Payload>[] payload() default {};

}
