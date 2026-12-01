package com.oscarnaranjo.employeeapi.repository;

import com.oscarnaranjo.employeeapi.domain.Employee;
import com.oscarnaranjo.employeeapi.domain.Sex;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository repository;

    @Test
    void shouldSearchCaseInsensitivePartialFullName() {
        Employee employee = new Employee();
        employee.setFirstName("Ana");
        employee.setMiddleName("Sofia");
        employee.setPaternalLastName("López");
        employee.setMaternalLastName("Díaz");
        employee.setAge(30);
        employee.setSex(Sex.FEMALE);
        employee.setBirthDate(LocalDate.now().minusYears(30));
        employee.setPosition("Engineer");
        repository.saveAndFlush(employee);

        List<Employee> result = repository.searchByName("sofia lópez");

        assertThat(result).extracting(Employee::getFirstName).containsExactly("Ana");
    }
}
