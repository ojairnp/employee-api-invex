package com.oscarnaranjo.employeeapi.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.oscarnaranjo.employeeapi.domain.Sex;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Size;
import java.time.LocalDate;

@AgeMatchesBirthDate
public class EmployeeCreateRequest {

    @NotBlank @Size(max = 60)
    private String firstName;
    @Size(max = 60)
    private String middleName;
    @NotBlank @Size(max = 60)
    private String paternalLastName;
    @Size(max = 60)
    private String maternalLastName;
    @NotNull @Min(16) @Max(100)
    private Integer age;
    @NotNull
    private Sex sex;
    @NotNull @Past
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate birthDate;
    @NotBlank @Size(max = 100)
    private String position;
    private Boolean active = true;

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public String getPaternalLastName() { return paternalLastName; }
    public void setPaternalLastName(String paternalLastName) { this.paternalLastName = paternalLastName; }
    public String getMaternalLastName() { return maternalLastName; }
    public void setMaternalLastName(String maternalLastName) { this.maternalLastName = maternalLastName; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public Sex getSex() { return sex; }
    public void setSex(Sex sex) { this.sex = sex; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
