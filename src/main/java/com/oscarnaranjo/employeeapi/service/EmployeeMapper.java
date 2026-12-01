package com.oscarnaranjo.employeeapi.service;

import com.oscarnaranjo.employeeapi.api.dto.EmployeeCreateRequest;
import com.oscarnaranjo.employeeapi.api.dto.EmployeeResponse;
import com.oscarnaranjo.employeeapi.api.dto.EmployeeUpdateRequest;
import com.oscarnaranjo.employeeapi.domain.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeCreateRequest request) {
        Employee employee = new Employee();
        employee.setFirstName(normalize(request.getFirstName()));
        employee.setMiddleName(normalizeNullable(request.getMiddleName()));
        employee.setPaternalLastName(normalize(request.getPaternalLastName()));
        employee.setMaternalLastName(normalizeNullable(request.getMaternalLastName()));
        employee.setAge(request.getAge());
        employee.setSex(request.getSex());
        employee.setBirthDate(request.getBirthDate());
        employee.setPosition(normalize(request.getPosition()));
        employee.setActive(request.getActive() == null || request.getActive());
        return employee;
    }

    public void update(Employee employee, EmployeeUpdateRequest request) {
        if (request.getFirstName() != null) employee.setFirstName(normalize(request.getFirstName()));
        if (request.getMiddleName() != null) employee.setMiddleName(normalizeNullable(request.getMiddleName()));
        if (request.getPaternalLastName() != null) employee.setPaternalLastName(normalize(request.getPaternalLastName()));
        if (request.getMaternalLastName() != null) employee.setMaternalLastName(normalizeNullable(request.getMaternalLastName()));
        if (request.getAge() != null) employee.setAge(request.getAge());
        if (request.getSex() != null) employee.setSex(request.getSex());
        if (request.getBirthDate() != null) employee.setBirthDate(request.getBirthDate());
        if (request.getPosition() != null) employee.setPosition(normalize(request.getPosition()));
        if (request.getActive() != null) employee.setActive(request.getActive());
    }

    public EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(employee.getId(), employee.getFirstName(), employee.getMiddleName(),
                employee.getPaternalLastName(), employee.getMaternalLastName(), employee.getAge(),
                employee.getSex(), employee.getBirthDate(), employee.getPosition(),
                employee.getCreatedAt(), employee.isActive());
    }

    private String normalize(String value) { return value.trim().replaceAll("\\s+", " "); }
    private String normalizeNullable(String value) {
        if (value == null || value.trim().isEmpty()) return null;
        return normalize(value);
    }
}
