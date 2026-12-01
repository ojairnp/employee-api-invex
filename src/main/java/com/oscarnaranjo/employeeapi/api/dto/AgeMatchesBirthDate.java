package com.oscarnaranjo.employeeapi.api.dto;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AgeMatchesBirthDateValidator.class)
public @interface AgeMatchesBirthDate {
    String message() default "age must match birthDate";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
