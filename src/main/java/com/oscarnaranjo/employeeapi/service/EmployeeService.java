package com.oscarnaranjo.employeeapi.service;

import com.oscarnaranjo.employeeapi.api.dto.EmployeeCreateRequest;
import com.oscarnaranjo.employeeapi.api.dto.EmployeeResponse;
import com.oscarnaranjo.employeeapi.api.dto.EmployeeUpdateRequest;
import com.oscarnaranjo.employeeapi.domain.Employee;
import com.oscarnaranjo.employeeapi.exception.EmployeeNotFoundException;
import com.oscarnaranjo.employeeapi.exception.InvalidEmployeeDataException;
import com.oscarnaranjo.employeeapi.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EmployeeService {
    private static final int MAX_BATCH_SIZE = 100;

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeService(EmployeeRepository repository, EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<EmployeeResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    public EmployeeResponse findById(Long id) {
        return mapper.toResponse(requireEmployee(id));
    }

    public List<EmployeeResponse> search(String name) {
        String normalized = name == null ? "" : name.trim();
        if (normalized.length() < 2) {
            throw new InvalidEmployeeDataException("Search name must contain at least 2 characters");
        }
        return repository.searchByName(normalized).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public List<EmployeeResponse> create(List<EmployeeCreateRequest> requests) {
        if (requests == null || requests.isEmpty()) {
            throw new InvalidEmployeeDataException("At least one employee is required");
        }
        if (requests.size() > MAX_BATCH_SIZE) {
            throw new InvalidEmployeeDataException("A maximum of 100 employees is allowed per request");
        }
        List<Employee> saved = repository.saveAll(requests.stream().map(mapper::toEntity).collect(Collectors.toList()));
        return saved.stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public EmployeeResponse update(Long id, EmployeeUpdateRequest request) {
        Employee employee = requireEmployee(id);
        mapper.update(employee, request);
        int calculatedAge = Period.between(employee.getBirthDate(), LocalDate.now()).getYears();
        if (calculatedAge != employee.getAge()) {
            throw new InvalidEmployeeDataException("age must match birthDate");
        }
        return mapper.toResponse(repository.save(employee));
    }

    @Transactional
    public void delete(Long id) {
        Employee employee = requireEmployee(id);
        repository.delete(employee);
    }

    private Employee requireEmployee(Long id) {
        return repository.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));
    }
}
