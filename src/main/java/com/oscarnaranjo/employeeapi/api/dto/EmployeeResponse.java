package com.oscarnaranjo.employeeapi.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.oscarnaranjo.employeeapi.domain.Sex;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public class EmployeeResponse {
    private final Long id;
    private final String firstName;
    private final String middleName;
    private final String paternalLastName;
    private final String maternalLastName;
    private final Integer age;
    private final Sex sex;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private final LocalDate birthDate;
    private final String position;
    private final OffsetDateTime createdAt;
    private final boolean active;

    public EmployeeResponse(Long id, String firstName, String middleName, String paternalLastName,
                            String maternalLastName, Integer age, Sex sex, LocalDate birthDate,
                            String position, OffsetDateTime createdAt, boolean active) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.paternalLastName = paternalLastName;
        this.maternalLastName = maternalLastName;
        this.age = age;
        this.sex = sex;
        this.birthDate = birthDate;
        this.position = position;
        this.createdAt = createdAt;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getPaternalLastName() { return paternalLastName; }
    public String getMaternalLastName() { return maternalLastName; }
    public Integer getAge() { return age; }
    public Sex getSex() { return sex; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getPosition() { return position; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public boolean isActive() { return active; }
}
