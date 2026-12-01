package com.oscarnaranjo.employeeapi.service;

import com.oscarnaranjo.employeeapi.api.dto.EmployeeCreateRequest;
import com.oscarnaranjo.employeeapi.api.dto.EmployeeResponse;
import com.oscarnaranjo.employeeapi.api.dto.EmployeeUpdateRequest;
import com.oscarnaranjo.employeeapi.domain.Employee;
import com.oscarnaranjo.employeeapi.domain.Sex;
import com.oscarnaranjo.employeeapi.exception.EmployeeNotFoundException;
import com.oscarnaranjo.employeeapi.exception.InvalidEmployeeDataException;
import com.oscarnaranjo.employeeapi.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;
    private EmployeeService service;

    @BeforeEach
    void setUp() {
        service = new EmployeeService(repository, new EmployeeMapper());
    }

    @Test
    void shouldReturnEmployeeById() {
        when(repository.findById(1L)).thenReturn(Optional.of(employee()));

        EmployeeResponse result = service.findById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getFirstName()).isEqualTo("Oscar");
    }

    @Test
    void shouldThrowWhenEmployeeDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(99L))
                .isInstanceOf(EmployeeNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void shouldCreateEmployeesAsOneTransaction() {
        EmployeeCreateRequest request = createRequest();
        when(repository.saveAll(any())).thenAnswer(invocation -> {
            List<Employee> employees = invocation.getArgument(0);
            employees.get(0).setId(1L);
            employees.get(0).setCreatedAt(OffsetDateTime.now());
            return employees;
        });

        List<EmployeeResponse> result = service.create(Collections.singletonList(request));

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getPosition()).isEqualTo("Backend Developer");
        verify(repository).saveAll(any());
    }

    @Test
    void shouldRejectEmptyBatch() {
        assertThatThrownBy(() -> service.create(Collections.emptyList()))
                .isInstanceOf(InvalidEmployeeDataException.class);
    }

    @Test
    void shouldRejectInconsistentAgeAfterUpdate() {
        Employee employee = employee();
        EmployeeUpdateRequest request = new EmployeeUpdateRequest();
        request.setAge(employee.getAge() - 1);
        when(repository.findById(1L)).thenReturn(Optional.of(employee));

        assertThatThrownBy(() -> service.update(1L, request))
                .isInstanceOf(InvalidEmployeeDataException.class)
                .hasMessageContaining("birthDate");
    }

    @Test
    void shouldDeleteExistingEmployee() {
        Employee employee = employee();
        when(repository.findById(1L)).thenReturn(Optional.of(employee));

        service.delete(1L);

        verify(repository).delete(employee);
    }

    private Employee employee() {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setFirstName("Oscar");
        employee.setPaternalLastName("Naranjo");
        employee.setAge(37);
        employee.setSex(Sex.MALE);
        employee.setBirthDate(LocalDate.now().minusYears(37));
        employee.setPosition("Backend Developer");
        employee.setCreatedAt(OffsetDateTime.now());
        employee.setActive(true);
        return employee;
    }

    private EmployeeCreateRequest createRequest() {
        EmployeeCreateRequest request = new EmployeeCreateRequest();
        request.setFirstName(" Oscar ");
        request.setPaternalLastName("Naranjo");
        request.setAge(37);
        request.setSex(Sex.MALE);
        request.setBirthDate(LocalDate.now().minusYears(37));
        request.setPosition("Backend Developer");
        return request;
    }
}
