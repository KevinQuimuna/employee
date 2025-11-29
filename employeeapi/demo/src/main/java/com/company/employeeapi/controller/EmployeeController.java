package com.company.employeeapi.controller;

import com.company.employeeapi.dto.EmployeeRequestDTO;
import com.company.employeeapi.dto.EmployeeResponseDTO;
import com.company.employeeapi.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para operaciones CRUD de Employee
 * Endpoint base: /api/v1/employees
 */
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * GET /api/v1/employees
     * Obtiene todos los empleados
     */
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {
        log.info("GET /api/v1/employees - Fetching all employees");
        List<EmployeeResponseDTO> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    /**
     * GET /api/v1/employees/{id}
     * Obtiene un empleado por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id) {
        log.info("GET /api/v1/employees/{} - Fetching employee by ID", id);
        EmployeeResponseDTO employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    /**
     * POST /api/v1/employees
     * Crea un nuevo empleado
     */
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {
        log.info("POST /api/v1/employees - Creating new employee");
        EmployeeResponseDTO createdEmployee = employeeService.createEmployee(employeeRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }

    /**
     * PUT /api/v1/employees/{id}
     * Actualiza un empleado existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {
        log.info("PUT /api/v1/employees/{} - Updating employee", id);
        EmployeeResponseDTO updatedEmployee = employeeService.updateEmployee(id, employeeRequestDTO);
        return ResponseEntity.ok(updatedEmployee);
    }

    /**
     * DELETE /api/v1/employees/{id}
     * Elimina un empleado
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteEmployee(@PathVariable Long id) {
        log.info("DELETE /api/v1/employees/{} - Deleting employee", id);
        employeeService.deleteEmployee(id);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Employee deleted successfully");
        response.put("employeeId", id);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/v1/employees/status/{status}
     * Obtiene empleados por estado
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesByStatus(
            @PathVariable String status) {
        log.info("GET /api/v1/employees/status/{} - Fetching employees by status", status);
        List<EmployeeResponseDTO> employees = employeeService.getEmployeesByStatus(status);
        return ResponseEntity.ok(employees);
    }

    /**
     * GET /api/v1/employees/position/{position}
     * Obtiene empleados por posición
     */
    @GetMapping("/position/{position}")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesByPosition(
            @PathVariable String position) {
        log.info("GET /api/v1/employees/position/{} - Fetching employees by position", position);
        List<EmployeeResponseDTO> employees = employeeService.getEmployeesByPosition(position);
        return ResponseEntity.ok(employees);
    }

    /**
     * GET /api/v1/employees/search?name={name}
     * Busca empleados por nombre
     */
    @GetMapping("/search")
    public ResponseEntity<List<EmployeeResponseDTO>> searchEmployeesByName(
            @RequestParam String name) {
        log.info("GET /api/v1/employees/search?name={} - Searching employees", name);
        List<EmployeeResponseDTO> employees = employeeService.searchEmployeesByName(name);
        return ResponseEntity.ok(employees);
    }

    /**
     * GET /api/v1/employees/salary/greater-than?amount={amount}
     * Obtiene empleados con salario mayor o igual al especificado
     */
    @GetMapping("/salary/greater-than")
    public ResponseEntity<List<EmployeeResponseDTO>> getEmployeesBySalary(
            @RequestParam BigDecimal amount) {
        log.info("GET /api/v1/employees/salary/greater-than?amount={}", amount);
        List<EmployeeResponseDTO> employees =
                employeeService.getEmployeesBySalaryGreaterThan(amount);
        return ResponseEntity.ok(employees);
    }

    /**
     * GET /api/v1/employees/statistics/average-salary
     * Obtiene el salario promedio
     */
    @GetMapping("/statistics/average-salary")
    public ResponseEntity<Map<String, Object>> getAverageSalary() {
        log.info("GET /api/v1/employees/statistics/average-salary");
        BigDecimal avgSalary = employeeService.getAverageSalary();

        Map<String, Object> response = new HashMap<>();
        response.put("averageSalary", avgSalary);
        response.put("currency", "USD");

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/v1/employees/statistics/count-by-position?position={position}
     * Cuenta empleados por posición
     */
    @GetMapping("/statistics/count-by-position")
    public ResponseEntity<Map<String, Object>> countEmployeesByPosition(
            @RequestParam String position) {
        log.info("GET /api/v1/employees/statistics/count-by-position?position={}", position);
        Long count = employeeService.countEmployeesByPosition(position);

        Map<String, Object> response = new HashMap<>();
        response.put("position", position);
        response.put("count", count);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/v1/employees/health
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Employee API");
        response.put("version", "1.0.0");
        return ResponseEntity.ok(response);
    }
}