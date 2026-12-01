package com.oscarnaranjo.employeeapi.api.dto;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.time.Clock;
import java.time.Period;

public class AgeMatchesBirthDateValidator implements ConstraintValidator<AgeMatchesBirthDate, EmployeeCreateRequest> {

    private final Clock clock;

    public AgeMatchesBirthDateValidator() {
        this(Clock.systemDefaultZone());
    }

    AgeMatchesBirthDateValidator(Clock clock) {
        this.clock = clock;
    }

    @Override
    public boolean isValid(EmployeeCreateRequest request, ConstraintValidatorContext context) {
        if (request == null || request.getAge() == null || request.getBirthDate() == null) {
            return true;
        }
        return Period.between(request.getBirthDate(), java.time.LocalDate.now(clock)).getYears()
                == request.getAge();
    }
}
