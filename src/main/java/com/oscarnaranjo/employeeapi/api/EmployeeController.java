package com.oscarnaranjo.employeeapi.api;

import com.oscarnaranjo.employeeapi.api.dto.EmployeeCreateRequest;
import com.oscarnaranjo.employeeapi.api.dto.EmployeeResponse;
import com.oscarnaranjo.employeeapi.api.dto.EmployeeUpdateRequest;
import com.oscarnaranjo.employeeapi.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import javax.validation.constraints.Size;
import java.util.List;

@Validated
@RestController
@RequestMapping("/employees")
@Tag(name = "Employees", description = "Employee management operations")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "List all employees")
    public List<EmployeeResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an employee by ID")
    public EmployeeResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Search employees by partial name")
    public List<EmployeeResponse> search(@RequestParam @Size(min = 2, max = 100) String name) {
        return service.search(name);
    }

    @PostMapping
    @Operation(summary = "Create one or many employees",
            description = "The body may be a single object or an array of up to 100 objects.")
    public ResponseEntity<List<EmployeeResponse>> create(
            @RequestBody @Valid List<@Valid EmployeeCreateRequest> requests) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(requests));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update all or selected employee fields")
    public EmployeeResponse update(@PathVariable Long id, @RequestBody @Valid EmployeeUpdateRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an employee")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
