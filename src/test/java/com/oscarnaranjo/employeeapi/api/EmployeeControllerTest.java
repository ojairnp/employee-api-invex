package com.oscarnaranjo.employeeapi.api;

import com.oscarnaranjo.employeeapi.api.dto.EmployeeResponse;
import com.oscarnaranjo.employeeapi.api.error.GlobalExceptionHandler;
import com.oscarnaranjo.employeeapi.config.SecurityConfig;
import com.oscarnaranjo.employeeapi.domain.Sex;
import com.oscarnaranjo.employeeapi.exception.EmployeeNotFoundException;
import com.oscarnaranjo.employeeapi.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
@Import({SecurityConfig.class, GlobalExceptionHandler.class})
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private EmployeeService service;

    @Test
    void shouldRejectAnonymousRequest() throws Exception {
        mockMvc.perform(get("/employees"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "API_USER")
    void shouldReturnEmployees() throws Exception {
        EmployeeResponse employee = new EmployeeResponse(1L, "Oscar", null, "Naranjo", null,
                37, Sex.MALE, LocalDate.now().minusYears(37), "Backend Developer",
                OffsetDateTime.now(), true);
        when(service.findAll()).thenReturn(Collections.singletonList(employee));

        mockMvc.perform(get("/employees").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].firstName").value("Oscar"));
    }

    @Test
    @WithMockUser(roles = "API_USER")
    void shouldReturnConsistentNotFoundError() throws Exception {
        when(service.findById(404L)).thenThrow(new EmployeeNotFoundException(404L));

        mockMvc.perform(get("/employees/404"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.path").value("/employees/404"));
    }
}
