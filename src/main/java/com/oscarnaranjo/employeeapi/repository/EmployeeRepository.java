package com.oscarnaranjo.employeeapi.repository;

import com.oscarnaranjo.employeeapi.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("select e from Employee e where " +
            "lower(concat(e.firstName, ' ', coalesce(e.middleName, ''), ' ', " +
            "e.paternalLastName, ' ', coalesce(e.maternalLastName, ''))) " +
            "like lower(concat('%', :name, '%')) order by e.paternalLastName, e.firstName")
    List<Employee> searchByName(@Param("name") String name);
}
